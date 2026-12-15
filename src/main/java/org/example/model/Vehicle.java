package org.example.model;
public abstract class Vehicle {
    private final String id;
    private String name;
    private double rate;
    protected Vehicle(String id, String name, double rate) {
        this.id = id; update(name, rate);
    }
    public String getId(){return id;}
    public String getName(){return name;}
    public double getRate(){return rate;}
    public void update(String name,double rate){
        if(name.isBlank() || name.matches("(?s).*[\r\n,].*") || !Double.isFinite(rate) || rate<=0) throw new IllegalArgumentException("Invalid name or rate");
        this.name=name; this.rate=rate;
    }
    public abstract double calculateCost(int days);
    public String getType(){return getClass().getSimpleName();}
    protected double baseCost(int days){if(days<=0) throw new IllegalArgumentException("Days must be positive"); return rate*days;}
    public String toString(){return id+" | "+getType()+" | "+name+" | daily rate: "+rate;}
}
