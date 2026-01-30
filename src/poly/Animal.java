package poly;

public class Animal {
    void sound(){
        System.out.println("Animal make sound");
    }
}

class Dog extends Animal{
    public void sound(){
        super.sound();
        System.out.println("dog barks");
    }
}

class Main{
    public static void main(String[] args) {
        Animal d = new Dog();
        d.sound();
    }
}