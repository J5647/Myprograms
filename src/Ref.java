public class Ref {
    int a;

    public Ref(int a){
        this.a = a;
    }
}

class passbyRef{
    public static void main(String[] args) {
        Ref r = new  Ref(10);
        modify(r);
        System.out.println(r.a);
    }

    public static void modify(Ref r) {
        r.a = 30;
    }
}

