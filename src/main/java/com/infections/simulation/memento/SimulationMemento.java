package com.infections.simulation.memento;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.infections.simulation.app.Individual;

public class SimulationMemento {

    private final double n, m;
    private final double timeStep, totalTimeInSeconds;
    private final List<Individual> individuals;
    private Map<String, Double> contactTimers;


    public SimulationMemento(
        double n,
        double m,
        double timeStep,
        double totalTimeInSeconds,
        List<Individual> backupIndividuals,
        Map<String, Double> contactTimers
    ){
        this.n=n;
        this.m=m;
        this.timeStep=timeStep;
        this.totalTimeInSeconds=totalTimeInSeconds;
        this.individuals=new ArrayList<>();
        for(Individual i : backupIndividuals){
            this.individuals.add(new Individual(i));
        }
        this.contactTimers=new HashMap<>(contactTimers);
    }
    
    public double getTimeStep(){
        return this.timeStep;
    }

    public double getTotalTimeInSeconds(){
        return this.totalTimeInSeconds;
    }

    public double getN(){
        return this.n;
    }
    
    public double getM(){
        return this.m;
    }

    public List<Individual> getIndividuals(){
        return this.individuals;
    }

    public Map<String, Double> getContactTimers(){
        return this.contactTimers;
    }

}