package interfacenew;

public class Cat implements Animals {
    public void makeSound() {
        System.out.println("Animals make Sound");
    }

    public void displaySound() {
        System.out.println("Animals always giving different sounds");
    }
}

class main{
    public static void main(String[] args) {
        Animals a = new Cat();
        a.displaySound();
        a.makeSound();
    }
}
