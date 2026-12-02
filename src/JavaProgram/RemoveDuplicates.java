package JavaProgram;

/*
 * Q: Remove duplicate characters from a string, keeping the first occurrence and the original order.
 *   Input:  "programming"
 *   Output: "progamin"
 * Edge cases: "", "aaaa", "abc" (no duplicates), "a b a" (spaces), "AaA" (case), null
 */

import java.util.HashMap;
import java.util.HashSet;

public class RemoveDuplicates {
    public String remove(String a) {
        if(a == null) return null;
        HashMap<Character, Integer> count = new HashMap<>();
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < a.length(); i++) {
            int freq = count.getOrDefault(a.charAt(i), 0);

            if(freq > 0) {
                freq += 1;
                count.put(a.charAt(i), freq);
            } else {
                count.put(a.charAt(i), 1);
                sb.append(a.charAt(i));
            }

        }
        return sb.toString();
    }

    public String removeWithSet(String a) {
        if(a == null) return null;

        StringBuilder sb = new StringBuilder();

        HashSet<Character> seen = new HashSet<>();
        for(int i = 0; i<a.length(); i++) {
            if(!seen.contains(a.charAt(i))){
                seen.add(a.charAt(i));
                sb.append(a.charAt(i));
            }

        }
        return sb.toString();
    }

    public static void main(String[] args) {
        RemoveDuplicates removeDuplicates = new RemoveDuplicates();

        System.out.println(removeDuplicates.removeWithSet("programming"));
        System.out.println(removeDuplicates.removeWithSet("a b a"));

//        System.out.println(removeDuplicates.remove("programming"));   // progamin
//        System.out.println(removeDuplicates.remove("hello"));         // helo
//        System.out.println(removeDuplicates.remove("aaaa"));          // a
//        System.out.println(removeDuplicates.remove("abc"));           // abc
//        System.out.println(removeDuplicates.remove("banana"));        // ban
//        System.out.println(removeDuplicates.remove("a b a"));         // "a b"
//        System.out.println(removeDuplicates.remove("AaA"));           // Aa
//        System.out.println(removeDuplicates.remove("mississippi"));   // misp
//        System.out.println(removeDuplicates.remove(""));              // ""
//        System.out.println(removeDuplicates.remove(null));            // decide
    }
}
