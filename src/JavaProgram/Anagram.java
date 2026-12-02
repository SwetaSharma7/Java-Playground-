package JavaProgram;

/*
 * Q: Check if two strings are anagrams (same chars, same counts, any order).
 *   Input:  "listen", "silent" → true
 *           "hello", "world"   → false
 * Edge cases: different lengths, "", "Listen"/"silent" (case?), null
 */

import java.util.HashMap;

public class Anagram {
    public boolean isAnagram (String a, String b) {
        HashMap<Character, Integer> result = new HashMap<>();
        if(a == null || b == null) return false;
        if(a.length() != b.length()) return false;

        for(int i= 0; i<a.length(); i++) {
            int freqA = result.getOrDefault(a.charAt(i), 0);
            result.put(a.charAt(i), freqA + 1);

            int freqB = result.getOrDefault(b.charAt(i), 0);
            result.put(b.charAt(i), freqB - 1);
        }

        for(Integer value : result.values()) {
            if (value != 0) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Anagram anagram = new Anagram();

        System.out.println(anagram.isAnagram("listen", "silent"));        // true
        System.out.println(anagram.isAnagram("hello", "world"));          // false
        System.out.println(anagram.isAnagram("triangle", "integral"));    // true
        System.out.println(anagram.isAnagram("aab", "abb"));              // false  (same letters, different counts)
        System.out.println(anagram.isAnagram("abc", "abcd"));             // false  (different lengths)
        System.out.println(anagram.isAnagram("a", "a"));                  // true
        System.out.println(anagram.isAnagram("", ""));                    // true
        System.out.println(anagram.isAnagram("Listen", "Silent"));        // decide: case-sensitive → false, ignore case → true
        System.out.println(anagram.isAnagram("dormitory", "dirtyroom"));  // true
        System.out.println(anagram.isAnagram("rat", "car"));              // false
        System.out.println(anagram.isAnagram(null, "abc"));               // false
    }
}
