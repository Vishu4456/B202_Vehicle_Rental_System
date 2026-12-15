package org.example.model;
public class Bike extends Vehicle {
    public Bike(String id,String name,double rate){super(id,name,rate);}
    @Override public double calculateCost(int days){return Math.round(baseCost(days)*0.9*100)/100.0;}
}
