package encapsulationnew;

class Box<T> {
    T Value;

    void set(T Value){
        this.Value = Value;
    }

    T get(){
        return Value;
    }
}
class Main {
    public static void main(String[] args) {
        Box<String> s = new Box<>();
        s.set("Hello");
        System.out.println("Value: " + s.get());

        Box<Integer> i = new Box<>();
        i.set(50);
        System.out.println("Value: " + i.get());

        Box<Double> d = new Box<>();
        d.set(100.50);
        System.out.println("Value: " + d.get());
    }
}
