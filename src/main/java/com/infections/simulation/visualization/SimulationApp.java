package com.infections.simulation.visualization;

import com.infections.simulation.app.Simulation;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.Scene;
import javafx.stage.Stage;
import com.infections.simulation.memento.SimulationCaretaker;

public class SimulationApp extends Application {

    private Simulation simulation;
    private SimulationView view;
    private SimulationCaretaker caretaker;
    private Label savedStatesLabel;
    private long lastUpdateTime = 0;

    private double timeAccumulator = 0;
    private double simulationTimeStep = 0.04;

    private static final double VIEW_WIDTH = 700;
    private static final double VIEW_HEIGHT = 700;
    
    private static final int SIM_N = 30;
    private static final int SIM_M = 30;
    private static final int INITIAL_POPULATION = 50;
    private static final double IMMUNITY_CHANCE = 0.1;
    private static final double INITIAL_INFECTION_CHANCE = 0.3;

    @Override
    public void start(Stage primaryStage){

        simulation = new Simulation(SIM_N, SIM_M, INITIAL_POPULATION, IMMUNITY_CHANCE, INITIAL_INFECTION_CHANCE);
        view = new SimulationView(simulation, VIEW_WIDTH, VIEW_HEIGHT);
        caretaker = new SimulationCaretaker(simulation);
        savedStatesLabel = new Label("Saved states: (none)");
        
        BorderPane root = new BorderPane();
        root.setCenter(view);
        
        Button saveButton = new Button("Save state (t)");
        saveButton.setOnAction(e -> {
            caretaker.saveState();
            updateSavedStatesLabel();
        });
        
        TextField indexField = new TextField();
        indexField.setPromptText("Enter index (t)");
        indexField.setPrefWidth(100);
        
        Button loadButton = new Button("Load state (t)");
        loadButton.setOnAction(e -> {

            String inputText = indexField.getText();

            if(inputText == null || inputText.trim().isEmpty()) {
                showAlert(AlertType.WARNING, "Empty field", "Index field is empty. Write in a whole number.");
                return;
            }

            try{
                int t = Integer.parseInt(inputText.trim());
                caretaker.restoreState(t);
                updateSavedStatesLabel();
            }
            catch(NumberFormatException ex){
                showAlert(AlertType.WARNING, "Wrong value", "There is no possibility to process value: '" + inputText + "'. Make sure that you input a whole number.");
            }
        });
        
        HBox buttonPane = new HBox(10, saveButton, indexField, loadButton, savedStatesLabel);
        root.setTop(buttonPane);

        startSimulationTimer();

        Scene scene = new Scene(root, VIEW_WIDTH, VIEW_HEIGHT);
        primaryStage.setTitle("Infection Simulation");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void updateSavedStatesLabel() {
        int historySize = caretaker.getHistorySize();
        if (historySize == 0) {
            savedStatesLabel.setText("Saved states: (none)");
            return;
        }

        StringBuilder sb = new StringBuilder("Saved states: ");
        for (int i = 0; i < historySize; i++) {
            sb.append(i);
            if (i < historySize - 1) {
                sb.append(", ");
            }
        }
        savedStatesLabel.setText(sb.toString());
    }

    private void startSimulationTimer() {
        new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (lastUpdateTime > 0) {
                    double elapsedSeconds = (now - lastUpdateTime) / 1_000_000_000.0;
                    timeAccumulator += elapsedSeconds;

                    while (timeAccumulator >= simulationTimeStep) {
                        simulation.updateLogic();
                        timeAccumulator -= simulationTimeStep;
                    }
                }
                
                view.draw();
                lastUpdateTime = now;
            }
        }.start();
    }

    public void showAlert(AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();

    }
    
    public static void main(String[] args) {
        launch(args);
    }
}