package Ex1;

import java.awt.*;

public class Cylinder extends Circle{
    private double height;

    public Cylinder(){
        super();
        this.height = 1.0;
    }

    public Cylinder(double radius){
        super(radius);
        this.height = 1.0;
    }

    public Cylinder(double radius, double height){
        super(radius);
        this.height = height;
    }

    public double getHeight(){
        return height;
    }

    public void setHeight(double height){
        this.height = height;
    }

    public double getVolumen(){
        return Math.PI*Math.pow(getRadius(), 2)*this.height;
    }

    @Override
    public String toString(){
        return "Cilindro con el radio: " + this.getRadius() + "\nDe color: " + this.getColor()+ "\nCon el area: " + this.getArea() +"\nCon el alto:" + this.getHeight() + "\nCon volumen:" + this.getVolumen();
    }

}