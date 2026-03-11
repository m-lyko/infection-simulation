package com.infections.simulation.vectors2D;

public interface IVector {

    public double abs();
    public double cdot(IVector param);
    public double getX();
    public double getY();
    public void setComponents(double x, double y);
    
}
