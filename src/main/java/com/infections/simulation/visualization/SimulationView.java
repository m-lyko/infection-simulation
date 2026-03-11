package com.infections.simulation.visualization;

import com.infections.simulation.app.Individual;
import com.infections.simulation.app.Simulation;
import com.infections.simulation.states.*;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import java.util.List;

public class SimulationView extends Pane {
    
    private final Simulation simulation;
    private final double SIMULATION_WIDTH; // width in meters
    private final double SIMULATION_HEIGHT; // height in meters
    private static final double INDIVIDUAL_RADIUS = 10.0;

    public SimulationView(Simulation simulation, double viewWidth, double viewHeight) {
        this.simulation = simulation;
        setPrefSize(viewWidth, viewHeight);
        
        double[] nm = simulation.getWidthAndHeight();
        this.SIMULATION_WIDTH = nm[0];
        this.SIMULATION_HEIGHT = nm[1];
    }

    public void draw() {
        this.getChildren().clear();
        
        double viewWidth = getWidth();
        double viewHeight = getHeight();
        
        List<Individual> individuals = simulation.getIndividuals();

        for (Individual individual : individuals) {
            
            // Convert simulation coordinates (meters) to view pixels
            double simX = individual.getPosition().getX();
            double simY = individual.getPosition().getY();

            double viewX = (simX / SIMULATION_WIDTH) * viewWidth;
            double viewY = (simY / SIMULATION_HEIGHT) * viewHeight;

            Circle circle = new Circle(viewX, viewY, INDIVIDUAL_RADIUS);
            
            circle.setFill(getColor(individual.getHealthState()));
            
            this.getChildren().add(circle);
        }
    }
    
    private Color getColor(HealthState state) {
        if (state instanceof ImmuneState) {
            return Color.BLUE;
        } else if (state instanceof SymptomaticState) {
            return Color.RED;
        } else if (state instanceof AsymptomaticState){
            return Color.MAGENTA;
        } 
        else {
            return Color.GRAY;
        }
    }
}