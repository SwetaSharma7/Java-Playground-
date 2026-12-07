package JavaProgram;

/*
 * Q: Count the number of words in a sentence.
 *   Input:  "hello world from java"
 *   Output: 4
 * Edge cases: "", only spaces, leading/trailing spaces, multiple spaces between words, single word, null
 */

public class CountWords {
    public int count(String s) {
        if(s == null) return 0;

        int count = 0;
        for(int i = 0; i < s.length(); i++) {
            if(s.charAt(i) != ' ' && (i == 0 || s.charAt(i-1) == ' ')){
                count++;
            }
        }
        return count;
    }

//    public int count(String s) {
//        if (s == null || s.trim().isEmpty()) return 0;
//
//        int count = 0;
//
//        for (int i = 0; i < s.length() - 1; i++) {
//            if (s.charAt(i) != ' ' && s.charAt(i + 1) == ' ') {
//                count++;
//            }
//        }
//        if (s.charAt(s.length() - 1) != ' ') {
//            count++;
//        }
//
//        return count;
//    }

    public static void main(String[] args) {
        CountWords countWords = new CountWords();

        System.out.println(countWords.count("hello world from java"));   // 4
        System.out.println(countWords.count("java"));                    // 1
        System.out.println(countWords.count(""));                        // 0
        System.out.println(countWords.count("     "));                   // 0
        System.out.println(countWords.count("  leading spaces"));        // 2
        System.out.println(countWords.count("trailing spaces   "));      // 2
        System.out.println(countWords.count("two    spaces between"));   // 3
        System.out.println(countWords.count("a b c d e"));               // 5
        System.out.println(countWords.count("Hello, world!"));           // 2
        System.out.println(countWords.count(null));                      // 0
    }
}
