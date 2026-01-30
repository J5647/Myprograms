package Shape;

public interface Shapes {
    double calculateArea();
}
class Circle implements Shapes{
    double radius;
    Circle(double radius){
        this.radius = radius;
    }
    public double calculateArea() {
        return 3.14 * radius * radius;
    }
}
class Rectangle implements  Shapes {
    double length,width;

    Rectangle(double length,double width) {
        this.length = length;
        this.width = width;
    }
    public double calculateArea() {
        return length * width;
    }
}
 class Main{
    public static void main(String[] args) {
        Shapes s1 = new Circle(5);
        Shapes s2 = new Rectangle(4,6);

        System.out.println("Circle Area: " + s1.calculateArea());
        System.out.println("Rectangle Area: " + s2.calculateArea());
    }
}
