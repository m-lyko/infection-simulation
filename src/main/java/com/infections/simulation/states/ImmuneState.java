package com.infections.simulation.states;

import com.infections.simulation.app.Individual;

public class ImmuneState extends HealthState {
    
    private double transmissionProbability;

    public ImmuneState(Individual individual){
        super(individual);
        this.transmissionProbability = 0;
    }

    @Override
    public HealthState copy(Individual newOwner){
        return new ImmuneState(newOwner);
    }

    @Override
    public double getTransmissionProbability(){
        return this.transmissionProbability;
    }

    @Override
    public HealthState updateTime (double timeStep){
        // Immune state does not change over time
        return this;
    }


}
