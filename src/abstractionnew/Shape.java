package abstractionnew;

abstract class Shape {
    abstract void display();
    public void data(){
        System.out.println("concreate method");
    }
}
class Circle extends Shape {
    public void display() {
        System.out.println("This is abstract method from abstract class");
    }

    public static void main(String[] args) {
        Shape s = new Circle();
        s.data();
        s.display();
    }
}