package com.infections.simulation.states;

import java.util.Random;

import com.infections.simulation.app.Individual;

public abstract class InfectedState extends HealthState {
    
    private double timeElapsed;
    private final double timeToRecover;
    private static final double MIN_RECOVERY_TIME = 20.0;
    private static final double RECOVERY_TIME_VARIANCE = 10.0;

    public InfectedState(Individual individual){
        super(individual);
        Random random = new Random();
        this.timeToRecover = random.nextDouble() * RECOVERY_TIME_VARIANCE + MIN_RECOVERY_TIME;
        this.timeElapsed = 0;
    }

    public InfectedState(Individual individual, InfectedState oldState){
        super(individual);
        this.timeToRecover = oldState.timeToRecover;
        this.timeElapsed = oldState.timeElapsed;
    }

    @Override
    public abstract double getTransmissionProbability();

    @Override
    public HealthState updateTime(double timeStep){
        
        this.timeElapsed += timeStep;

        if(this.timeElapsed >= this.timeToRecover){
            return new ImmuneState(super.individual);
        }

        return this;
    }

}
