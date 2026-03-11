package com.infections.simulation.memento;

import java.util.ArrayList;
import java.util.List;

import com.infections.simulation.app.Simulation;

public class SimulationCaretaker {

    private Simulation simulation;
    private List<SimulationMemento> history;

    public SimulationCaretaker(Simulation simulation){
        this.simulation = simulation;
        this.history = new ArrayList<SimulationMemento>();
    }

    public void saveState(){
        this.history.add(this.simulation.saveMemento());
    }

    public void restoreState(int index){
        if(index>=0 && index<=this.history.size()-1){
            simulation.restoreMemento(history.get(index));
            // Truncate history to the restored state
            if(index < history.size() - 1){
                history.subList(index + 1, history.size()).clear();
            }
        }
    }

    public int getHistorySize(){
        return this.history.size();
    }

}
