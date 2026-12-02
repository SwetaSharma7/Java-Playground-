package JavaProgram;

/*
 * Q: Count frequency of each character in a string.
 *   Input:  "hello"
 *   Output: {e=1, h=1, l=2, o=1}
 * Edge cases: "", "aaa", "a b" (space counts?)
 */

import java.util.HashMap;

public class CountFrequency {
    public HashMap<Character, Integer> returnFrequency(String s) {
        HashMap<Character, Integer> count = new HashMap<>();
        if(s == null) {
            return count;
        }
        char[] c = s.toCharArray();
        int n = c.length;
        for(int i = 0; i<n; i++) {
            int freq = count.getOrDefault(c[i], 0);
            if(freq > 0) {
                freq+=1;
                count.put(c[i], freq);
            } else {
                count.put(c[i], 1);
            }
        }
        return count;
    }
    public static void main(String[] args) {
        String s1 = "Hello ";
        String s2 = "hello HELLO byee BYEE";
        String s3 = "  ";
        String s4 = "";
        String s5 = "zzzwkjehf jdh iwdj idjiqhdqd awehsf ";
        String s6 = "Hello";
        CountFrequency countFrequency = new CountFrequency();
        System.out.println(countFrequency.returnFrequency(s1));
        System.out.println(countFrequency.returnFrequency(s2));
        System.out.println(countFrequency.returnFrequency(s3));
        System.out.println(countFrequency.returnFrequency(s4));
        System.out.println(countFrequency.returnFrequency(s5));
        System.out.println(countFrequency.returnFrequency(s6));
        System.out.println(countFrequency.returnFrequency(null));
    }
}
