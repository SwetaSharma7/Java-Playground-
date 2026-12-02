package JavaProgram;

public class StringCompression {
    public String compress(String s) {
        if(s == null) return null;
        if(s.isEmpty()) return "";

        int count = 1;
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < s.length()-1; i++) {
            if(s.charAt(i) == s.charAt(i+1)) {
                count ++;
            } else {
                sb.append(s.charAt(i));
                sb.append(count);
                count = 1;
            }
        }

        sb.append(s.charAt(s.length() - 1));
        sb.append(count);

        return sb.toString();
    }

    public static void main(String[] args) {
        StringCompression stringCompression = new StringCompression();

        System.out.println(stringCompression.compress("aabcccccaaa"));   // a2b1c5a3
        System.out.println(stringCompression.compress("aaabbb"));        // a3b3
        System.out.println(stringCompression.compress("abc"));           // a1b1c1
        System.out.println(stringCompression.compress("aaaa"));          // a4
        System.out.println(stringCompression.compress("a"));             // a1
        System.out.println(stringCompression.compress("aabbaa"));        // a2b2a2
        System.out.println(stringCompression.compress("aaAA"));          // a2A2
        System.out.println(stringCompression.compress("zzzzzzzzzzzz"));  // z12
        System.out.println(stringCompression.compress("abbbbbbc"));      // a1b6c1
        System.out.println(stringCompression.compress(""));              // ""
        System.out.println(stringCompression.compress(null));            // decide
    }
}
