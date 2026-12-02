package JavaProgram;

/*
 * Q: Reverse words in a sentence.
 *
 * Part A: Reverse each word in place (keep word order).
 *   Input:  "I am a girl"
 *   Output: "I ma a lrig"
 *
 * Part B: Reverse the word order.
 *   Input:  "I am a girl"
 *   Output: "girl a am I"
 *
 * Approach 1 (simple): split by space, loop from the last word to the first, join.
 * Approach 2 (no extra array): reverse each word, then reverse the whole string.
 *
 * Time: O(n)   Space: O(n)
 * Edge cases: "", "  ", single word "Hello", multiple spaces "I  am"
 */

public class ReverseWord {
    public String reverse(String s) {
        String[] arr = s.split(" ");
        int n = arr.length;

        for(int i = 0; i < n; i++) {
            char[] word = arr[i].toCharArray();
            int l = 0;
            int r = word.length-1;
            while(l < r){
                char temp = word[l];
                word[l] = word[r];
                word[r] = temp;

                l++;
                r--;
            }
            arr[i] = new String(word);
        }
//        return Arrays.toString(arr);
        return String.join(" ", arr);

    }

    public char[] reverseWhole(String s) {
        char[] arr = s.toCharArray();
        int n = arr.length;
        int l = 0;
        int r = n-1;
        while(l < r) {
            char temp = arr[l];
            arr[l] = arr[r];
            arr[r] = temp;

            l++;
            r--;
        }
        return arr;
    }

    public static void main(String[] args) {
        ReverseWord reverseWord = new ReverseWord();
        System.out.println(reverseWord.reverseWhole(reverseWord.reverse("Hello")));
        System.out.println(reverseWord.reverseWhole(reverseWord.reverse("  ")));
        System.out.println(reverseWord.reverseWhole(reverseWord.reverse("")));
        System.out.println(reverseWord.reverseWhole(reverseWord.reverse("ab cd")));
        System.out.println(reverseWord.reverseWhole(reverseWord.reverse("le ar ni ing")));
        System.out.println(reverseWord.reverseWhole(reverseWord.reverse("I am a girl")));
    }
}
