package org.example.model;
public record Rental(String id,String vehicleId,String customerId,int days,double cost,boolean returned) {
    public Rental complete(){return new Rental(id,vehicleId,customerId,days,cost,true);}
}
