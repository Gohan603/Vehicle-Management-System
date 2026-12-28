
package service;

import java.util.ArrayList;
import model.Vehicle;
    
public class VehicleService {
    private final ArrayList<Vehicle>vehicles =  new ArrayList<>();

//Register vechile
public boolean registerVehicle(Vehicle vehicle){
    for(Vehicle v: vehicles){
        if(v.getRegistrationNumber()
                .equalsIgnoreCase(vehicle.getRegistrationNumber())){
            return false;
        }
    }
    vehicles.add(vehicle);
    return true;
}

// get vechile list 

public ArrayList<Vehicle>getVehicles(){
    return vehicles;
    
}
//dispatch vechile

public boolean dispatchVehicle(String registrationNumber){
    for(Vehicle v : vehicles){
        if(v.getRegistrationNumber()
                .equalsIgnoreCase(registrationNumber)
                && v.getStatus().equals("Registered")){
            v.setStatus("Dispatched");
                    return true;
        }
    }
    return false;
  }
}

