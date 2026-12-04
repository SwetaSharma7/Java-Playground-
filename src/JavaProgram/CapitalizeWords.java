package JavaProgram;

/*
 * Q: Capitalize the first letter of each word in a sentence.
 *   Input:  "hello world from java"
 *   Output: "Hello World From Java"
 * Edge cases: "", single word, already capitalized, extra spaces, words starting with a digit, null
 */

import java.util.Arrays;

public class CapitalizeWords {
    public String capitalize(String s) {
        if (s == null) return null;
        if (s.isEmpty()) return "";

        StringBuilder sb = new StringBuilder();

        char f = Character.toUpperCase(s.charAt(0));
        sb.append(f);

        for (int i = 1; i < s.length(); i++) {

            if (s.charAt(i) == ' ') {
                sb.append(" ");
                while (i + 1 < s.length() && s.charAt(i + 1) == ' ') {
                    i++;
                    sb.append(" ");
                }

                if (i + 1 < s.length()) {
                    i++;
                    char capital = Character.toUpperCase(s.charAt(i));
                    sb.append(capital);
                }

            } else {
                sb.append(s.charAt(i));
            }
        }

        return sb.toString();
    }

//    public String capitalize(String s) {
//        if(s == null) return null;
//        if(s.isEmpty()) return "";
//        String[] str = s.split(" ");
//        for(int i = 0; i < str.length; i++) {
//            if(str[i].isEmpty()) continue;
//            int asciiValue = str[i].charAt(0);
//            if(asciiValue >= 97 && asciiValue <= 122 ){
//                String[] temp = str[i].split("");
//                temp[0] = temp[0].toUpperCase();
////                System.out.println(String.join("", temp));
//                str[i] = String.join("", temp);
//            }
//        }
////        System.out.println(Arrays.toString(str));
//        return String.join(" ", str);
//    }

    public static void main(String[] args) {
        CapitalizeWords capitalizeWords = new CapitalizeWords();

        System.out.println(capitalizeWords.capitalize("hello world from java"));   // Hello World From Java
        System.out.println(capitalizeWords.capitalize("java"));                    // Java
        System.out.println(capitalizeWords.capitalize("Hello world"));             // Hello World
        System.out.println(capitalizeWords.capitalize("i love sdet"));             // I Love Sdet
        System.out.println(capitalizeWords.capitalize("a b c"));                   // A B C
        System.out.println(capitalizeWords.capitalize("hELLO wORLD"));             // HELLO WORLD
        System.out.println(capitalizeWords.capitalize("1st place winner"));        // 1st Place Winner
        System.out.println(capitalizeWords.capitalize("  leading spaces"));        // "  Leading Spaces"
        System.out.println(capitalizeWords.capitalize(""));                        // ""
        System.out.println(capitalizeWords.capitalize(null));
        System.out.println(capitalizeWords.capitalize("two  spaces")); // Two  Spaces
        System.out.println(capitalizeWords.capitalize("hello "));      // "Hello "
    }
}
