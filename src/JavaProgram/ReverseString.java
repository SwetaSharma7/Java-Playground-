package JavaProgram;

public class ReverseString {
    public String reverse(String s) {
        if(s == null) {
            return null;
        }
        char[] arr = s.toCharArray();
        int n = arr.length;
        int i = 0;
        int j = n-1;

        while(i<j){
            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            i++;
            j--;
        }
        return new String(arr);
    }

    public static void main(String[] args) {
        ReverseString reverseString = new ReverseString();
        System.out.println(reverseString.reverse("Hello"));
        System.out.println(reverseString.reverse("h"));
        System.out.println(reverseString.reverse("he"));
        System.out.println(reverseString.reverse("Sweta"));
        System.out.println(reverseString.reverse("  "));
        System.out.println(reverseString.reverse(""));
        System.out.println(reverseString.reverse("ab cd"));
        System.out.println(reverseString.reverse("le ar ni ing"));
        System.out.println(reverseString.reverse(null));
        System.out.println(reverseString.reverse("I am a girl"));
    }
}
