public class MainEx {
    public static void main(String[] args) {
        StringBuilder s = new StringBuilder("Hello");
        System.out.println(s);

        s.append("world");
        System.out.println(s);

        s.insert(6,"java");
        System.out.println(s);

        s.reverse();
        System.out.println(s);

        s.delete(5,9);
        System.out.println(s);
    }
}
