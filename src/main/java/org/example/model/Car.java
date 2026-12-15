package org.example.model;
public class Car extends Vehicle {
    public Car(String id,String name,double rate){super(id,name,rate);}
    @Override public double calculateCost(int days){return Math.round(baseCost(days)*1.0*100)/100.0;}
}
