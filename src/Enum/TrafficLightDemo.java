package Enum;

 public class TrafficLightDemo {
    public static void main(String[] args) {
        TrafficLight signal = TrafficLight.RED; // change value to test

        switch (signal){

            case RED:

                System.out.println("RED Stop the vehicle");
                break;
            case YELLOW:
                System.out.println("YELLOW: get ready to move");
                break;
            case GREEN:
                System.out.println("GREEN: Go");
                break;
            default:

                System.out.println("Invalid signal");
        }

    }
}
