package JavaProgram;

/*
 * Q: Check if a string is a palindrome (reads the same both ways).
 *   Input:  "madam" → true,  "hello" → false
 * Edge cases: "", "a", "Madam" (case?), null
 */

public class Palindrome {
   public boolean split(String s) {
       if(s == null){
           return false;
       }

       int n = s.length();
       int i = 0;
       int j = n-1;
       while(i<j) {
           if(s.charAt(i) != s.charAt(j)) {
               return false;
           }
           i++;
           j--;
       }
       return true;
   }

    public static void main(String[] args){
        Palindrome palindrome = new Palindrome();
        System.out.println(palindrome.split("madam"));
        System.out.println(palindrome.split("Madam"));
        System.out.println(palindrome.split("helloolleh"));
        System.out.println(palindrome.split("hello"));
        System.out.println(palindrome.split(""));
        System.out.println(palindrome.split(" "));
        System.out.println(palindrome.split(null));
    }
}
