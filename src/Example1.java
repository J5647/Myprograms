public class Example1 {
    public static void main(String[] args) {
        String s1 = "Hello";
        System.out.println("Orginal String " + s1);
        System.out.println(s1.toUpperCase());
        System.out.println(s1.toLowerCase());
        System.out.println(s1.length());
        System.out.println(s1.charAt(2));
        System.out.println(s1.replace("H","h"));
        System.out.println(s1.concat("world"));
        System.out.println(s1.contains("k"));
        System.out.println(s1.substring(2,4));

        String s2 = "  Hey everyone   ";
        System.out.println(s2);
        System.out.println(s2.trim());


        String s3 = "Hello welcome,to string, in java";
        String[] s = s3.split(" ");
        for(String str : s){
            System.out.println(str);
        }
    }
}
