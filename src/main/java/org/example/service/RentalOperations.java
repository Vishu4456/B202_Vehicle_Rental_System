package org.example.service;
import org.example.model.Rental;
public interface RentalOperations {
    Rental rent(String vehicleId,String customerId,int days);
    void returnVehicle(String rentalId);
}
