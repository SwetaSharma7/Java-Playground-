package JavaProgram;
import java.util.Arrays;

/*
 * Q: Swap two numbers without using a third (temp) variable.
 *   Input:  a = 5, b = 10
 *   Output: a = 10, b = 5
 * Edge cases: same numbers (7, 7), zero (0, 9), negatives (-3, 8),
 *             large numbers (Integer.MAX_VALUE, 1) → overflow?
 */

import java.sql.Array;
import java.util.Arrays;

public class SwapWithoutVar {
    public String swap(int a, int b) {
         a = a+b;
         b = a-b;
         a = a-b;

        return Arrays.toString(new int[]{a, b});
    }

    public static void main(String[] args) {
        SwapWithoutVar swapWithoutVar = new SwapWithoutVar();

        System.out.println(swapWithoutVar.swap(5, 10));                  // a=10, b=5
        System.out.println(swapWithoutVar.swap(7, 7));                   // a=7, b=7
        System.out.println(swapWithoutVar.swap(0, 9));                   // a=9, b=0
        System.out.println(swapWithoutVar.swap(-3, 8));                  // a=8, b=-3
        System.out.println(swapWithoutVar.swap(-4, -6));                 // a=-6, b=-4
        System.out.println(swapWithoutVar.swap(100, 1));                 // a=1, b=100
        System.out.println(swapWithoutVar.swap(Integer.MAX_VALUE, 1));  // a=1, b=2147483647
    }
}
