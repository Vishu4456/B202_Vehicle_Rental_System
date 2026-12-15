package org.example.service;
import org.example.model.*;
import org.example.exception.RentalException;
import java.util.*;
public class RentalService implements RentalOperations {
    private final Map<String,Vehicle> vehicles=new LinkedHashMap<>();
    private final Map<String,Customer> customers=new LinkedHashMap<>();
    private final Map<String,Rental> rentals=new LinkedHashMap<>();
    private String id(){return UUID.randomUUID().toString();}
    public static Vehicle createVehicle(String type,String id,String name,double rate){
        return switch(type.toLowerCase(Locale.ROOT)){
            case "car" -> new Car(id,name,rate);
            case "bike" -> new Bike(id,name,rate);
            case "van" -> new Van(id,name,rate);
            default -> throw new RentalException("Unknown vehicle type");
        };
    }
    public Vehicle addVehicle(String type,String name,double rate){Vehicle v=createVehicle(type,id(),name,rate); vehicles.put(v.getId(),v);return v;}
    public Vehicle find(String id){Vehicle v=vehicles.get(id);if(v==null)throw new RentalException("Vehicle not found");return v;}
    public void update(String id,String name,double rate){if(!available(id))throw new RentalException("Vehicle is rented");find(id).update(name,rate);}
    public void delete(String id){find(id);if(rentals.values().stream().anyMatch(r->r.vehicleId().equals(id)))throw new RentalException("Vehicle has rental history; cannot delete");vehicles.remove(id);}
    public Customer register(String name){if(name.isBlank()||name.contains(",")||name.contains("\n")||name.contains("\r"))throw new RentalException("Invalid customer name");Customer c=new Customer(id(),name);customers.put(c.id(),c);return c;}
    public boolean available(String id){find(id);return rentals.values().stream().noneMatch(r->r.vehicleId().equals(id)&&!r.returned());}
    public Rental rent(String vehicleId,String customerId,int days){
        Vehicle v=find(vehicleId);if(!customers.containsKey(customerId))throw new RentalException("Customer not found");
        if(!available(vehicleId))throw new RentalException("Vehicle unavailable");
        if(days<1||days>365)throw new RentalException("Days must be 1 to 365");
        Rental r=new Rental(id(),vehicleId,customerId,days,v.calculateCost(days),false);rentals.put(r.id(),r);return r;
    }
    public void returnVehicle(String id){Rental r=rentals.get(id);if(r==null||r.returned())throw new RentalException("No active rental with this ID");rentals.put(id,r.complete());}
    public List<Vehicle> vehicles(){return List.copyOf(vehicles.values());}
    public List<Customer> customers(){return List.copyOf(customers.values());}
    public List<Rental> rentals(){return List.copyOf(rentals.values());}
    public void restore(Vehicle v){vehicles.put(v.getId(),v);}
    public void restore(Customer c){customers.put(c.id(),c);}
    public void restore(Rental r){rentals.put(r.id(),r);}
}
