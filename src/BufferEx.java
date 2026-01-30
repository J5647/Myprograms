public class BufferEx {
    public static void main(String[] args) {
        StringBuffer s = new StringBuffer("Hello");
        System.out.println(s);

        s.append("world");
        System.out.println(s);

        s.insert(5,"java");
        System.out.println(s);

        s.reverse();
        System.out.println(s);

        s.delete(4,8);
        System.out.println(s);
    }
}
