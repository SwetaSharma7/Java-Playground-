package JavaProgram;

import java.util.HashMap;

public class FirstNonRepeating {
    /*
     * Q: Find the first non-repeating character in a string.
     *   Input:  "swiss"
     *   Output: 'w'
     * Edge cases: "aabb" (none), "", "a", null
     */

    //Using hash:
    public String nonRepHash(String s) {
        if(s == null || s.isEmpty()){
            return "";
        }

        HashMap<Character, Integer> count = new HashMap<>();
        for(int i = 0; i<s.length(); i++) {
            int freq = count.getOrDefault(s.charAt(i), 0);
            if(freq > 0){
                freq += 1;
                count.put(s.charAt(i), freq);
            } else {
                count.put(s.charAt(i), 1);
            }
        }
        for(int i = 0; i < s.length(); i++){
            if(count.get(s.charAt(i)) == 1) return String.valueOf(s.charAt(i));
        }
        return "";
    }

    // Using nested loop:
    public String nonRep(String s) {
        char[] c = s.toCharArray();
//        String ans = "";
        for (int i = 0; i < c.length; i++) {
            boolean found = false;
            for(int j = 0; j < c.length; j++) {
                if(i != j && c[i] == c[j]) {
                    found = true;
                    break;
                }
            }
            if(!found) return String.valueOf(c[i]);
//            ans = String.valueOf(c[i]);
        }
        return "";
//        return ans;
    }

    public static void main(String[] args) {
        FirstNonRepeating FirstNonRepeating = new FirstNonRepeating();
        System.out.println(FirstNonRepeating.nonRep("swiss"));
        System.out.println(FirstNonRepeating.nonRep("swiswisp"));

        System.out.println(FirstNonRepeating.nonRepHash("swiss"));
        System.out.println(FirstNonRepeating.nonRepHash("swiswisp"));
        System.out.println(FirstNonRepeating.nonRepHash(""));
        System.out.println(FirstNonRepeating.nonRepHash(" "));
    }
}
