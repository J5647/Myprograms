public class StringPalindrome {
    public static void main(String[] args) {
        //palindrome check
        String s1 = "madam";
        String s2 = "hello";

        System.out.println(isPalindrome(s1)); // true
        System.out.println(isPalindrome(s2)); // false

        //Remove vowels
        String str = "Hello World";
        System.out.println(removevowels(str)); // Hll Wrld
    }
    static boolean isPalindrome(String s){
        String rev = " ";
        for (int i = s.length() -1; i>= 0; i--){
            rev = rev + s.charAt(i);
        }
        return s.equals(rev);
    }
    static String removevowels(String s) {
        return s.replaceAll("AEIOU","aeiou");
    }
}




