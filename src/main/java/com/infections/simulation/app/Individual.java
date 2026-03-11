package com.infections.simulation.app;

import com.infections.simulation.vectors2D.*;

import static java.lang.Math.cos;
import static java.lang.Math.sin;

import java.util.Random;

import com.infections.simulation.states.*;


public class Individual {


    private static final double MAX_SPEED = 2.5;
    private static final double MAX_ANGLE_CHANGE = 10.0;
    private static final double MAX_SPEED_CHANGE = 0.1;
    private static final double FULL_CIRCLE_DEGREES = 360.0;
    
    private static int idCounter = 0;
    private int id;
    private Vector2D position;
    private IVector direction; // velocity = direction + speed
    private double speedPerSecond;
    private HealthState healthState;
    Random random = new Random();

    public Individual(double width, double height){
        double angle = Math.toRadians(random.nextDouble()*FULL_CIRCLE_DEGREES);
        this.id = idCounter++;
        this.position = new Vector2D(random.nextDouble()*width, random.nextDouble()*height);
        this.direction = new Vector2D(cos(angle), sin(angle));
        this.speedPerSecond = random.nextDouble(MAX_SPEED);
        this.healthState = new NonInfectedState(this);
    }

    public Individual(Individual source){
        this.id = source.id;
        this.speedPerSecond = source.speedPerSecond;
        this.random = source.random;
        this.position = new Vector2D(source.position.getX(), source.position.getY());
        this.direction = new Vector2D(source.direction.getX(), source.direction.getY());
        this.healthState = source.healthState.copy(this);
    }

    /**
     * 
     * Checks if infection occurs based on given probability and updates the health state.
     * @return true if infection occurred, false otherwise
     */
    public boolean checkInfection(double probability){
        if(this.healthState instanceof NonInfectedState){
            if(random.nextDouble()<=probability){
                if(random.nextBoolean()){
                    this.setHealthState(new SymptomaticState(this));
                }
                else{
                    this.setHealthState(new AsymptomaticState(this));
                }
                return true;
            }
        }
        return false;
    }
    
    public void move(double timeStep){
        if(random.nextBoolean()){
            double speedChange = random.nextDouble() * (2*MAX_SPEED_CHANGE) - MAX_SPEED_CHANGE; // Range: [-0.1, 0.1]
            double newSpeed = this.speedPerSecond + speedChange;
            if(newSpeed>=0 && newSpeed<=MAX_SPEED){ 
                this.speedPerSecond = newSpeed;
            }
        }
        if(random.nextBoolean()){
            double angleChange = random.nextDouble() * (2*MAX_ANGLE_CHANGE) - MAX_ANGLE_CHANGE; 
            Vector2DPolarAdapter directionPolar = new Vector2DPolarAdapter((Vector2D)this.direction);
            double newAngle = Math.toRadians(directionPolar.getAngle() + angleChange);
            this.direction.setComponents(cos(newAngle), sin(newAngle));
        }
        double newX = position.getX() + direction.getX() * speedPerSecond * timeStep;
        double newY = position.getY() + direction.getY() * speedPerSecond * timeStep;
        this.position.setComponents(newX, newY);
    }
    
    public boolean disappearsAtBoundary(double width, double height){
        double x = this.position.getX();
        double y = this.position.getY();

        boolean hitX = (x <= 0 || x >= width);
        boolean hitY = (y <=0 || y >= height);

        if(hitX || hitY) {
            
            if(random.nextBoolean()) {
                return true;
            }
            
            if(hitX) {
                this.direction.setComponents(-this.direction.getX(), this.direction.getY());
                this.position.setComponents(x<=0 ? 0 : width, y);
            }

            if(hitY) {
                this.direction.setComponents(this.direction.getX(), -this.direction.getY());
                this.position.setComponents(x, y<=0 ? 0 : height);
            }

            return false;
        }

        return false;
    }

    public IVector getDirection(){
        return this.direction;
    }
    
    public int getID(){
        return this.id;
    }
    
    public Vector2D getPosition(){
        return this.position;
    }
    
    public HealthState getHealthState(){
        return this.healthState;
    }
    
    public void setHealthState(HealthState healthState){
        this.healthState = healthState;
    }

    public void updateState(double timeStep){
        this.healthState = this.healthState.updateTime(timeStep);
    }
}

