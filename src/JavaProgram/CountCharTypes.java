package JavaProgram;

/*
 * Q: Count vowels, consonants, digits and special characters in a string.
 *   Input:  "Hello World 123!"
 *   Output: vowels=3, consonants=7, digits=3, special=3
 *   (spaces count as special characters)
 * Edge cases: "", only digits, only special chars, uppercase vowels, null
 */

public class CountCharTypes {
    public String count(String s) {
        if(s == null) return null;

        int n = s.length();
        int vowels = 0;
        int consonants = 0;
        int digits = 0;
        int special = 0;

        for(int i = 0; i < n; i++) {
            char ch = Character.toLowerCase(s.charAt(i));
            if (Character.isLetter(ch)) {
                if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels ++;
                } else consonants++;

            } else if (Character.isDigit(ch)) {
                digits++;
            } else {
                special++;
            }
        }

        return "Vowels=" +vowels+ ", Consonants=" +consonants+ ", Digits=" +digits+ ", Special=" +special;
    }

    public static void main(String[] args) {
        CountCharTypes countCharTypes = new CountCharTypes();

        System.out.println(countCharTypes.count("Hello World 123!"));   // vowels=3, consonants=7, digits=3, special=3
        System.out.println(countCharTypes.count("aeiou"));              // vowels=5, consonants=0, digits=0, special=0
        System.out.println(countCharTypes.count("AEIOU"));              // vowels=5, consonants=0, digits=0, special=0
        System.out.println(countCharTypes.count("bcdfg"));              // vowels=0, consonants=5, digits=0, special=0
        System.out.println(countCharTypes.count("12345"));              // vowels=0, consonants=0, digits=5, special=0
        System.out.println(countCharTypes.count("@#$ %"));              // vowels=0, consonants=0, digits=0, special=5
        System.out.println(countCharTypes.count("Java8 is #1"));        // vowels=3, consonants=4, digits=2, special=3
        System.out.println(countCharTypes.count("a"));                  // vowels=1, consonants=0, digits=0, special=0
        System.out.println(countCharTypes.count(""));                   // vowels=0, consonants=0, digits=0, special=0
        System.out.println(countCharTypes.count(null));                 // decide
    }
}
