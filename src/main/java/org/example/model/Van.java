package org.example.model;
public class Van extends Vehicle {
    public Van(String id,String name,double rate){super(id,name,rate);}
    @Override public double calculateCost(int days){return Math.round(baseCost(days)*1.15*100)/100.0;}
}
