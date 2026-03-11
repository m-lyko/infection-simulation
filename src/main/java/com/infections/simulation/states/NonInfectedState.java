package com.infections.simulation.states;

import com.infections.simulation.app.Individual;

public class NonInfectedState extends HealthState {
 
    private double transmissionProbability;

    public NonInfectedState(Individual individual){
        super(individual);
        this.transmissionProbability = 0;
    }

    @Override
    public HealthState copy(Individual newOwner){
        return new NonInfectedState(newOwner);
    }    
    
    @Override
    public double getTransmissionProbability(){
        return this.transmissionProbability;
    }

    @Override
    public HealthState updateTime(double timeStep){
        return this;
    }
}
