package com.infections.simulation.vectors2D;
import static java.lang.Math.atan2;
import static java.lang.Math.toDegrees;

public class Vector2DPolarAdapter implements IVector, IVectorPolar{

    private Vector2D srcVector;

    public Vector2DPolarAdapter(Vector2D srcVector){
        this.srcVector=srcVector;
    }
    
    public double abs(){
        return this.srcVector.abs();
    }

    @Override
    public double getAngle() {
        return toDegrees(atan2(this.srcVector.getY(), this.srcVector.getX()));

    }

    @Override
    public double cdot(IVector param) {
        return this.srcVector.cdot(param);
    }

    @Override
    public double getX(){
        return srcVector.getX();
    }

    @Override
    public double getY(){
        return srcVector.getY();
    }    

    @Override
    public void setComponents(double x, double y){
        srcVector.setComponents(x, y);
    }
}
