package JavaProgram;

/*
 * Q: Check if a number is an Armstrong number.
 *   An Armstrong number equals the sum of its digits,
 *   each raised to the power of the number of digits.
 *   Return true or false.
 *   Input:  153
 *   Output: true   (1³ + 5³ + 3³ = 1 + 125 + 27 = 153)
 * Edge cases: 0, single digit, negative, 4-digit, non-Armstrong
 */

public class Armstrong {
    public boolean isArmstrong(int n) {
        if (n == 0) return true;
        if (n < 0) return false;

        int original = n;
        int temp = n;

        int count = 0;
        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        temp = n;
        int sum = 0;

        // Calculate Armstrong sum
        while (temp > 0) {
            int digit = temp % 10;
            sum += (int) Math.pow(digit, count);
            temp = temp / 10;
        }

        return sum == original;
    }

//    public boolean isArmstrong(int n) {
//        if (n < 0) return false;
//
//        String s = String.valueOf(n);
//        int l = s.length();
//        int sum = 0;
//
//        for(int i = 0; i < l; i++) {
//            int digit = s.charAt(i) - '0';
//            sum += (int) Math.pow(digit, l);
//        }
//        return (sum == n);
//    }

    public static void main(String[] args) {
        Armstrong obj = new Armstrong();

        System.out.println(obj.isArmstrong(153));    // true
        System.out.println(obj.isArmstrong(370));    // true
        System.out.println(obj.isArmstrong(371));    // true
        System.out.println(obj.isArmstrong(407));    // true
        System.out.println(obj.isArmstrong(9474));   // true   (4 digits → power 4)
        System.out.println(obj.isArmstrong(9475));   // false
        System.out.println(obj.isArmstrong(123));    // false
        System.out.println(obj.isArmstrong(10));     // false
        System.out.println(obj.isArmstrong(0));      // true
        System.out.println(obj.isArmstrong(5));      // true   (5¹ = 5)
        System.out.println(obj.isArmstrong(-153));   // false
    }
}
