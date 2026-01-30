package Inheritenc;

public class vehicle {
    String vehicleTypew = "Road Vehicle";

    void disaplayVehicleType(){
        System.out.println("Vehicle type: " +vehicleTypew);
    }
}
class car extends  vehicle{
    String brand = "Toyota";

    void displayCarDetails(){
        System.out.println("Car Brand:" + brand);
    }
}
class bike extends vehicle{
    int engineCC = 150;
    void displayBikeDetails(){
        System.out.println("Bike EngineCC: " + engineCC);
    }
}
class ElectricCar extends car{
    int batterycapacity = 75; // in kwh

    void displayElectriconicCarDetails(){
        System.out.println("Battery Capacity: " + batterycapacity + "kwh");
    }

    public static void main(String[] args) {
        System.out.println("Electric car Details:");
    ElectricCar ec = new ElectricCar();
    ec.disaplayVehicleType();
    ec.displayCarDetails();
    ec.displayElectriconicCarDetails();

        System.out.println();

        System.out.println("Bike Details: ");
        bike b = new bike();
        b.disaplayVehicleType();
        b.displayBikeDetails();
    }
}