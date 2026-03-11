package com.infections.simulation.states;

import com.infections.simulation.app.Individual;

public class AsymptomaticState extends InfectedState {

    public AsymptomaticState(Individual individual){
        super(individual);
    }

    public AsymptomaticState(Individual individual, InfectedState oldState){
        super(individual, oldState);
    }

    public HealthState copy(Individual newOwner){
        return new AsymptomaticState(newOwner, this);
    }

    @Override
    public double getTransmissionProbability(){
        return 0.5;
    }
    
}
