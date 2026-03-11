package com.infections.simulation.states;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import com.infections.simulation.app.Individual;

class HealthStateTest {

    @Test
    void testInfectedStateBecomesImmuneAfterRecoveryTime() {
        
        // given
        Individual individual = new Individual(100, 100);
        SymptomaticState infectedState = new SymptomaticState(individual);
        
        double largeTimeStep = 31.0; 

        // when
        HealthState newState = infectedState.updateTime(largeTimeStep);

        // then
        assertTrue(newState instanceof ImmuneState, "The state should change to ImmuneState after recovery.");
    }

    @Test
    void testNonInfectedStateDoesNotChangeOverTime() {
        
        // given
        Individual individual = new Individual(100, 100);
        NonInfectedState healthyState = new NonInfectedState(individual);

        // when
        HealthState newState = healthyState.updateTime(50.0);

        // then
        assertTrue(newState instanceof NonInfectedState, "The state of a healthy individual should not change spontaneously over time.");
    }
    
    @Test
    void testImmuneStateTransmissionProbabilityIsZero() {
       
        // given
        Individual individual = new Individual(100, 100);
        ImmuneState immuneState = new ImmuneState(individual);

        // when
        double probability = immuneState.getTransmissionProbability();

        // then
        assertEquals(0.0, probability, "An immuneindividual should not be able to get infected (0% transmission probability).");
    }
}