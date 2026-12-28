
package model;


public class Vehicle {
    //veriabes
    private String registrationNumber;
    private String vehicleType;
    private String driverName;
    private String destination;
    private String status;

//constructor
 public Vehicle(String registrationNumber,
         String vehicleType,
         String driverName,
         String destination){
         
      this.registrationNumber = registrationNumber;
      this.vehicleType = vehicleType;
      this.driverName = driverName;
      this.destination = destination;
      
      this.status = "Registered";
 }
      //getter method 

public String getRegistrationNumber(){
    return registrationNumber;

    }
public String getVehicleType(){
    return vehicleType;
}
public String getDriverName() {
        return driverName;
    }
public String getDestination(){
return destination;
}

public String getStatus(){
    return status;
}

 
public void setStatus(String status) {
    this.status = status;
}

    
}