public class ReverseString {
    public static void main(String[] args) {
        String inpurt = "Hello world";

        // StringBuilder object
        StringBuilder sb = new StringBuilder(inpurt);

        //reverse the string
        sb.reverse();

        System.out.println("Reversed string: " + sb.toString());
    }
}
