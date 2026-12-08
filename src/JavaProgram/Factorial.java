package JavaProgram;

/*
 * Q: Find the factorial of n.   n! = n × (n-1) × ... × 1,   and 0! = 1
 *   Return it as a long.
 *   Part 1 (loop):      factorialLoop(n)
 *   Part 2 (recursion): factorialRecursive(n)
 *   n < 0 → -1
 *   Input:  5
 *   Output: 120
 * Edge cases: 0, 1, negative, big n
 */

public class Factorial {
    public long factorialLoop(long n) {
        if (n < 0) return -1;
        if (n == 0) return 1;
        if (n == 1) return 1;

        long ans = 1;

        for(int i = 1; i <=n; i++) {
            ans = ans*i;
        }
        return ans;
    }
    public long factorialRecursive(long n) {
        if (n < 0) return -1;
        if (n == 0) return 1;
        if (n == 1) return 1;

        return n * factorialRecursive(n-1);
    }

    public static void main(String[] args) {
        Factorial factorial = new Factorial();

        System.out.println(factorial.factorialLoop(0));     // 1
        System.out.println(factorial.factorialLoop(1));     // 1
        System.out.println(factorial.factorialLoop(5));     // 120
        System.out.println(factorial.factorialLoop(10));    // 3628800
        System.out.println(factorial.factorialLoop(20));    // 2432902008176640000
        System.out.println(factorial.factorialLoop(-3));    // -1

        System.out.println("-------------------------------------------------------------");
        System.out.println(factorial.factorialRecursive(0));     // 1
        System.out.println(factorial.factorialRecursive(1));     // 1
        System.out.println(factorial.factorialRecursive(5));     // 120
        System.out.println(factorial.factorialRecursive(10));    // 3628800
        System.out.println(factorial.factorialRecursive(20));    // 2432902008176640000
        System.out.println(factorial.factorialRecursive(-3));    // -1
    }
}
