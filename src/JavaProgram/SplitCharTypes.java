package JavaProgram;

/*
 * Q: Split a string into three parts: letters, digits and special characters (keep the original order in each).
 *   Input:  "a1b2#c"
 *   Output: letters="abc", digits="12", special="#"
 * Edge cases: "", only letters, only digits, spaces (count as special), uppercase, null
 */

public class SplitCharTypes {
    public String split(String s) {
        if(s == null) return null;
        StringBuilder letter = new StringBuilder();
        StringBuilder digits = new StringBuilder();
        StringBuilder specials = new StringBuilder();

        for(int i = 0; i < s.length(); i++) {
            char ch = (s.charAt(i));
            if(Character.isLetter(ch)) {
                letter.append(ch);
            } else if (Character.isDigit(ch)) {
                digits.append(ch);
            } else specials.append(ch);
        }

        return "letters=" +letter+ ", digits=" +digits+ ", special=" +specials;
    }
    public static void main(String[] args) {
        SplitCharTypes splitCharTypes = new SplitCharTypes();

        System.out.println(splitCharTypes.split("a1b2#c"));          // letters=abc, digits=12, special=#
        System.out.println(splitCharTypes.split("Hello123"));        // letters=Hello, digits=123, special=
        System.out.println(splitCharTypes.split("@@99zz"));          // letters=zz, digits=99, special=@@
        System.out.println(splitCharTypes.split("a b c"));           // letters=abc, digits=, special=" " x2
        System.out.println(splitCharTypes.split("2024!Java#8"));     // letters=Java, digits=20248, special=!#
        System.out.println(splitCharTypes.split("ABC"));             // letters=ABC, digits=, special=
        System.out.println(splitCharTypes.split("789"));             // letters=, digits=789, special=
        System.out.println(splitCharTypes.split("$%^"));             // letters=, digits=, special=$%^
        System.out.println(splitCharTypes.split(""));                // letters=, digits=, special=
        System.out.println(splitCharTypes.split(null));              // decide
    }
}
