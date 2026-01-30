package hierarchical;

public class shape {
    void display(){
        System.out.println("parent method");
    }
}
class Rectangle extends shape{
    void draw(){
        System.out.println("Rectangle shape");
    }
}
class circle extends shape{
    void mycircle(){
        System.out.println("Rounded");
    }
}
class main{
    public static void main(String[] args) {
        Rectangle r = new Rectangle();
        r.draw();
        r.display();
        circle c = new circle();
        c.mycircle();
        c.display();
    }
}