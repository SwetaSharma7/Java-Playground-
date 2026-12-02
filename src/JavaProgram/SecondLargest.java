package JavaProgram;

/*
 * Q: Find the second largest number in an array without sorting.
 *   Input:  [10, 5, 20, 8]  → 10
 *           [5, 5, 5]       → no second largest
 * Edge cases: array of size 1, duplicates [20, 20, 10], negatives [-1, -5]
 */

public class SecondLargest {
    public int secLargest(int[] a) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        int n = a.length;
        for(int i = 0; i < n; i++) {
            if(a[i] > largest) {
                secondLargest = largest;
                largest = a[i];
            }
            else if(a[i]>secondLargest && a[i]!=largest) {
                secondLargest = a[i];
            }
        }
        return secondLargest;
    }

    public void helper(int[] a) {
        SecondLargest secondLargest = new SecondLargest();
        int result = secondLargest.secLargest(a);
        if(result == Integer.MIN_VALUE) {
            System.out.println("No 2nd largest number found..");
        } else {
            System.out.println(result);
        }
    }

    public static void main(String[] args) {
        SecondLargest secondLargest = new SecondLargest();
        secondLargest.helper(new int[]{10, 5, 20, 8});
        secondLargest.helper(new int[]{20, 10});
        secondLargest.helper(new int[]{1, 2, 3, 4, 5});
        secondLargest.helper(new int[]{5, 4, 3, 2, 1});
        secondLargest.helper(new int[]{7, 42, 13, 42, 9});
        secondLargest.helper(new int[]{20, 20, 10});
        secondLargest.helper(new int[]{-1, -5, -3});
        secondLargest.helper(new int[]{100, 3, 99, 1});
        secondLargest.helper(new int[]{5, 5, 5});
        secondLargest.helper(new int[]{8});
        secondLargest.helper(new int[]{});
    }
}
