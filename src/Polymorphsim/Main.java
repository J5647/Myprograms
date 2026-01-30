package Polymorphsim;

class ComplileTimeDemo {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println("Add 2 integers: " + calc.add(10,20));
        System.out.println("Add 2 double: " + calc.add(10.5,20.5));
        System.out.println("Add 3 integers: " + calc.add(10,20,30));
    }
}
