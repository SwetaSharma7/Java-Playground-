package JavaProgram;

import java.util.ArrayList;
import java.util.HashMap;

public class DuplicateChars {
    /*
     * Q: Find duplicate characters in a string.
     *   Input:  "programming"
     *   Output: [r, g, m]
     * Edge cases: "", "abc" (no duplicates), "aaa", null
     */

    public  ArrayList<Character> findDup(String s) {
        HashMap<Character, Integer> dup = new HashMap<>();
        ArrayList<Character> ans = new ArrayList<>();
        char[] ch = s.toCharArray();
        for(int i = 0; i < ch.length; i++){
           int freq =  dup.getOrDefault(ch[i], 0);
           if(freq > 0) {
               freq += 1;
               dup.put(ch[i], freq);
           } else {
               dup.put(ch[i], 1);
           }
        }

        for(char key : dup.keySet())
        if(dup.get(key) > 1 ) {
            ans.add(key);
        }
        return ans;
    }

    public static void main(String[] args) {
        DuplicateChars duplicateChars = new DuplicateChars();
        System.out.println(duplicateChars.findDup("Hello"));
        System.out.println(duplicateChars.findDup("programming"));
        System.out.println(duplicateChars.findDup(""));
        System.out.println(duplicateChars.findDup("  "));
        System.out.println(duplicateChars.findDup("..ad..adc.    "));
        System.out.println(duplicateChars.findDup("hey How are uu"));
        System.out.println(duplicateChars.findDup("a b c d AD BC CB DA"));
    }
}
