package com.infections.simulation.states;

import com.infections.simulation.app.Individual;

public abstract class HealthState {

    protected Individual individual;

    public HealthState(Individual individual){
        this.individual = individual;
    }

    public abstract HealthState copy(Individual newOwner);

    public abstract double getTransmissionProbability();

    public abstract HealthState updateTime(double timeStep);
}
