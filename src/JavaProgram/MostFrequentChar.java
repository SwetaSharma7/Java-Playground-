package JavaProgram;

/*
 * Q: Find the most frequent character in a string.
 *   Return it as a Character.
 *   Spaces are ignored. Upper and lower case are different ('A' != 'a').
 *   If there is a tie, return the one that appears first in the string.
 *   If there is no character to count, return null.
 *   Input:  "hello world"
 *   Output: l
 * Edge cases: tie, single char, case, digits, only spaces, "", null
 */

import java.util.HashMap;

public class MostFrequentChar {
    public Character find(String s) {
        if (s == null || s.isEmpty()) return null;

        Character ans = null;
        int maxFreq = 0;

        HashMap<Character, Integer> count = new HashMap<Character, Integer>();

        for(int i = 0; i < s.length(); i++) {
            if(s.charAt(i) == ' ') continue;
            int freq = count.getOrDefault(s.charAt(i), 0);
            if (freq > 0) {
                if(s.charAt(i) == ' ') continue;
                freq+=1;
                count.put(s.charAt(i), freq);
            } else {
                count.put(s.charAt(i), 1);
            }
        }
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(ch == ' ') continue;
            int freq = count.get(ch);
            if(freq > maxFreq) {
                maxFreq = freq;
                ans = ch;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        MostFrequentChar mostFrequentChar = new MostFrequentChar();

        System.out.println(mostFrequentChar.find("hello world"));   // l
        System.out.println(mostFrequentChar.find("aabbbcc"));       // b
        System.out.println(mostFrequentChar.find("abcabc"));        // a
        System.out.println(mostFrequentChar.find("mississippi"));   // i
        System.out.println(mostFrequentChar.find("java"));          // a
        System.out.println(mostFrequentChar.find("z"));             // z
        System.out.println(mostFrequentChar.find("AaBBb"));         // B
        System.out.println(mostFrequentChar.find("112233 3"));      // 3
        System.out.println(mostFrequentChar.find("   "));           // null
        System.out.println(mostFrequentChar.find(""));              // null
        System.out.println(mostFrequentChar.find(null));            // null
    }
}
