package JavaProgram;

/*
 * Q: Find the missing number in an array containing 1 to n with one number missing.
 *   Input:  [1, 2, 4, 5]  (n = 5) → 3
 * Edge cases: missing first [2, 3, 4] → 1, missing last [1, 2, 3] → 4
 */

public class MissingNumber {
    public int findMissing(int[] a, int n) {
        if(a == null) return -1;
        int arraySum = 0;
        int sum = 0;
        for(int i = 0; i <= a.length-1; i++) {
            arraySum += a[i];
        }
        sum = (n*(n+1))/2;                //formula for sum
//        for (int j = 1; j<=n; j++) {
//            sum += j;
//        }
        return sum-arraySum;
    }
    public static void main(String[] args) {
        MissingNumber missingNumber = new MissingNumber();

        System.out.println(missingNumber.findMissing(new int[]{1, 2, 4, 5}, 5));                  // 3
        System.out.println(missingNumber.findMissing(new int[]{2, 3, 4, 5}, 5));                  // 1  (first missing)
        System.out.println(missingNumber.findMissing(new int[]{1, 2, 3, 4}, 5));                  // 5  (last missing)
        System.out.println(missingNumber.findMissing(new int[]{5, 3, 1, 2}, 5));                  // 4  (unsorted)
        System.out.println(missingNumber.findMissing(new int[]{2}, 2));                           // 1
        System.out.println(missingNumber.findMissing(new int[]{1}, 2));                           // 2
        System.out.println(missingNumber.findMissing(new int[]{}, 1));                            // 1  (empty)
        System.out.println(missingNumber.findMissing(new int[]{9, 7, 1, 3, 2, 6, 4, 8, 10}, 10)); // 5
        System.out.println(missingNumber.findMissing(null, 5));                                   // decide: -1?
    }
}
