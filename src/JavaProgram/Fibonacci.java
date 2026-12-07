package JavaProgram;

/*
 * Q: Fibonacci series: 0, 1, 1, 2, 3, 5, 8, 13, ...
 *   Each number is the sum of the two before it. fib(0) = 0, fib(1) = 1.
 *
 *   Part 1 (loop):      series(n)       → List<Integer> of the first n numbers.
 *                                         n <= 0 → []
 *   Part 2 (recursion): nthRecursive(n) → the nth Fibonacci number (0-indexed).
 *                                         n < 0 → -1
 *   Input:  series(7)        Output: [0, 1, 1, 2, 3, 5, 8]
 *   Input:  nthRecursive(6)  Output: 8
 * Edge cases: 0, 1, 2, negative
 */

import java.util.*;

public class Fibonacci {
    public List<Integer> series(int n) {
        List<Integer> ans = new ArrayList<>();
        int first = 0;
        int second = 1;
        for(int i = 0; i < n; i++) {
            ans.add(first);
            int next = first + second;

            first = second;
            second = next;
        }
        return ans;
    }

    public int nthRecursive(int n) {
        if (n < 0) return -1;
        if (n == 0) return 0;
        if (n == 1) return 1;

        return nthRecursive(n-1) + nthRecursive(n-2);
    }

    public static void main(String[] args) {
        Fibonacci fibonacci = new Fibonacci();

        System.out.println(fibonacci.series(0));     // []
        System.out.println(fibonacci.series(1));     // [0]
        System.out.println(fibonacci.series(2));     // [0, 1]
        System.out.println(fibonacci.series(7));     // [0, 1, 1, 2, 3, 5, 8]
        System.out.println(fibonacci.series(10));    // [0, 1, 1, 2, 3, 5, 8, 13, 21, 34]
        System.out.println(fibonacci.series(-3));    // []
        System.out.println(fibonacci.series(50));     // Long

        System.out.println(fibonacci.nthRecursive(0));    // 0
        System.out.println(fibonacci.nthRecursive(1));    // 1
        System.out.println(fibonacci.nthRecursive(2));    // 1
        System.out.println(fibonacci.nthRecursive(6));    // 8
        System.out.println(fibonacci.nthRecursive(10));   // 55
        System.out.println(fibonacci.nthRecursive(-5));   // -1
    }
}
