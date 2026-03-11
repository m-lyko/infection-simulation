package com.infections.simulation.states;

import com.infections.simulation.app.Individual;

public class SymptomaticState extends InfectedState {

    public SymptomaticState(Individual individual){
        super(individual);
    }

    public SymptomaticState(Individual individual, InfectedState oldState){
        super(individual, oldState);
    }
    
    public HealthState copy(Individual newOwner){
        return new SymptomaticState(newOwner, this);
    }

    @Override
    public double getTransmissionProbability(){
        return 1.0;
    }
    
}
