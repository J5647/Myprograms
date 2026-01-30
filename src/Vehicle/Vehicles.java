package Vehicle;

public interface Vehicles {
    void start();

}
class Car implements  Vehicles{
    public void start() {
        System.out.println("Car is starting");
    }
}

class Bike implements Vehicles{
    public void start() {
        System.out.println("Bike is starting");
    }
}
class main{
    public static void main(String[] args) {
        Vehicles V1 = new Car();
        Vehicles V2 = new Bike();

        V1.start();
        V2.start();
    }
}