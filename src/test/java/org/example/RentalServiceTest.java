package org.example;
import org.example.service.RentalService;
import org.example.exception.RentalException;
import org.example.util.FileManager;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;
class RentalServiceTest {
    @Test void pricing(){var s=new RentalService();assertEquals(200.0,s.addVehicle("Car","A",100).calculateCost(2),0.001);assertEquals(180.0,s.addVehicle("Bike","B",100).calculateCost(2),0.001);assertEquals(230.0,s.addVehicle("Van","C",100).calculateCost(2),0.001);}
    @Test void lifecycle(){var s=new RentalService();var v=s.addVehicle("Car","A",100);var c=s.register("Alex");var r=s.rent(v.getId(),c.id(),2);assertFalse(s.available(v.getId()));assertThrows(RentalException.class,()->s.rent(v.getId(),c.id(),1));s.returnVehicle(r.id());assertTrue(s.available(v.getId()));assertThrows(RentalException.class,()->s.returnVehicle(r.id()));}
    @Test void invalid(){var s=new RentalService();assertThrows(IllegalArgumentException.class,()->s.addVehicle("Car","A",-1));assertThrows(RentalException.class,()->s.find("missing"));}
    @Test void persistence(@TempDir Path path)throws Exception{var s=new RentalService();var v=s.addVehicle("Van","A",100);var c=s.register("Alex");s.rent(v.getId(),c.id(),2);var f=new FileManager(path);f.save(s);var restored=f.load();assertEquals(1,restored.rentals().size());assertFalse(restored.available(v.getId()));}
}
