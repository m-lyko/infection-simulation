package com.infections.simulation.app;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import com.infections.simulation.memento.SimulationMemento;
import com.infections.simulation.states.*;
import com.infections.simulation.vectors2D.Vector2D;

public class Simulation {

    private static final double DEFAULT_TIME_STEP = 0.04;
    private static final double NEW_INDIVIDUAL_INFECTION_CHANCE = 0.1;
    private static final double INFECTION_RADIUS = 2.0;
    private static final double REQUIRED_CONTACT_TIME = 3.0;

    private double width, height;
    private double timeStep, totalTimeInSeconds;
    private List<Individual> individuals;
    private Map<String, Double> contactTimers;
    private Random random;
    private double initialImmunityChance;
    
    private enum Wall {
        LEFT, BOTTOM, RIGHT, TOP
    }

    public Simulation(int width, int height, int numberOfIndividuals, double initialImmunityChance, double initialInfectionChance){
        this.width = width;
        this.height = height;
        this.timeStep = DEFAULT_TIME_STEP;
        this.totalTimeInSeconds = 0;
        individuals = new ArrayList<>();
        contactTimers = new HashMap<>();
        random = new Random();
        this.initialImmunityChance = initialImmunityChance;
         
        for(int p=0; p<numberOfIndividuals; ++p){
            Individual i = new Individual(width, height);
            if(random.nextDouble() <= initialImmunityChance){
                i.setHealthState(new ImmuneState(i));
            }
            else{
                if(random.nextDouble() <= initialInfectionChance){
                    if(random.nextBoolean()){
                        i.setHealthState(new AsymptomaticState(i));
                    }
                    else{
                        i.setHealthState(new SymptomaticState(i));
                    }
                }
            }
            individuals.add(i);
        }
    }

    public double[] getWidthAndHeight(){
        return new double[] {this.width, this.height};
    }

    public List<Individual> getIndividuals(){
        return this.individuals;
    }

    public int getTotalTimeInSeconds(){
        return (int) this.totalTimeInSeconds;
    }

    public SimulationMemento saveMemento(){
        SimulationMemento memento = new SimulationMemento(
            this.width,
            this.height,
            this.timeStep,
            this.totalTimeInSeconds,
            this.individuals,
            this.contactTimers
        );
        return memento;
    }

    public void restoreMemento(SimulationMemento memento){
        this.width = memento.getN();
        this.height = memento.getM();
        this.timeStep = memento.getTimeStep();
        this.totalTimeInSeconds = memento.getTotalTimeInSeconds();
        this.contactTimers = new HashMap<>(memento.getContactTimers());
        this.individuals = new ArrayList<>();
        for(Individual ifromMemento : memento.getIndividuals()){
            this.individuals.add(new Individual(ifromMemento));
        }
    }

    public void updateLogic(){
        totalTimeInSeconds += this.timeStep;
        for(int k = individuals.size() - 1; k>=0; --k){
            Individual i = individuals.get(k);
            i.move(this.timeStep);
            i.updateState(this.timeStep);
            if(i.disappearsAtBoundary(this.width, this.height)) {
                individuals.remove(k);
                individuals.add(spawnIndividualAtRandomWall());
            }
        }
        updateInfectionTransmission();
    }

    private Individual spawnIndividualAtRandomWall() {
    
        Individual newIndividual = new Individual(this.width, this.height);
        Wall wall = Wall.values()[random.nextInt(Wall.values().length)];
        double newX = 0, newY = 0, angle = 0;
    
        switch(wall){
            case LEFT:
                newX = 0;
                newY = random.nextDouble() * this.height;
                angle = Math.toRadians(random.nextDouble()*180-90);
                break;
            case BOTTOM:
                newX = random.nextDouble() * this.width;
                newY = 0;
                angle = Math.toRadians(random.nextDouble()*180);                        
                break;
            case RIGHT:
                newX = this.width;
                newY = random.nextDouble() * this.height;
                angle = Math.toRadians(random.nextDouble()*180+90);                        
                break;
    
            case TOP:
                newX = random.nextDouble() * this.width;
                newY = this.height;
                angle = Math.toRadians(random.nextDouble()*180+180);                        
                break;
        }
    
        newIndividual.getPosition().setComponents(newX, newY);
        newIndividual.getDirection().setComponents(Math.cos(angle), Math.sin(angle));
    
        if(random.nextDouble() <= this.initialImmunityChance){
            newIndividual.setHealthState(new ImmuneState(newIndividual));
        }
        else if(random.nextDouble() <= NEW_INDIVIDUAL_INFECTION_CHANCE){
            if(random.nextBoolean()){
                newIndividual.setHealthState(new AsymptomaticState(newIndividual));
            }
            else{
                newIndividual.setHealthState(new SymptomaticState(newIndividual));
            }
        }

        return newIndividual;
    }

    public void updateInfectionTransmission(){

        for(int i=0; i<this.individuals.size(); ++i){
            Individual individualA = this.individuals.get(i);
            for(int j=i+1; j<this.individuals.size(); ++j){
                Individual individualB = this.individuals.get(j);
                if(
                    (individualA.getHealthState() instanceof NonInfectedState 
                    && individualB.getHealthState() instanceof InfectedState)
                    ||
                    (individualB.getHealthState() instanceof NonInfectedState 
                    && individualA.getHealthState() instanceof InfectedState)
                ){
                    double[] coord = {
                        individualA.getPosition().getX() - individualB.getPosition().getX(),
                        individualA.getPosition().getY() - individualB.getPosition().getY(),
                    };
                    Vector2D AminusB = new Vector2D(coord[0], coord[1]);
                    double distanceBetweenAandB = AminusB.abs();

                    // Generate a unique key for the pair
                    String pairID;
                    if(individualA.getID() < individualB.getID()){
                        pairID = individualA.getID() + "_" + individualB.getID();
                    }
                    else{
                        pairID = individualB.getID() + "_" + individualA.getID();
                    }

                    if(distanceBetweenAandB <= INFECTION_RADIUS){

                        double currentTime = contactTimers.getOrDefault(pairID, 0.0);
                        currentTime += this.timeStep;
                        contactTimers.put(pairID, currentTime);
                        
                        if(currentTime >= REQUIRED_CONTACT_TIME){
                            boolean infected = false;
                            // A is healthy, B is infected
                            if(individualA.getHealthState() instanceof NonInfectedState){
                                double probability = individualB.getHealthState().getTransmissionProbability();
                                infected = individualA.checkInfection(probability);
                            }
                            // B is healthy, A is infected
                            else{
                                double probability = individualA.getHealthState().getTransmissionProbability();
                                infected = individualB.checkInfection(probability);
                            }
                            if(infected)
                            contactTimers.remove(pairID);
                        }
                    }
                    else{
                        contactTimers.remove(pairID);
                    }
                }
            }
        }
    }
}