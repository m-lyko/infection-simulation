package com.infections.simulation.vectors2D;
public class Vector2D implements IVector {

    private double x;
    private double y;

    public Vector2D(double x, double y){
        this.x=x;
        this.y=y;
    }

    @Override
    public double getX(){
        return x;
    }

    @Override
    public double getY(){
        return y;
    }    

    public void setComponents(double x, double y){
        this.x=x;
        this.y=y;
    }

    @Override
    public double abs(){
        return Math.sqrt(x*x + y*y);
    }

    @Override
    public double cdot(IVector param){
        double x = param.getX();
        double y = param.getY();
        return this.x * x + this.y * y;
    }

}
