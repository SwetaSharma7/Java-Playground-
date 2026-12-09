package JavaProgram;

/*
 * Q: Check if a number is prime.
 *   A prime is greater than 1 and divisible only by 1 and itself.
 *   Return true or false.
 *   Input:  29
 *   Output: true
 * Edge cases: 0, 1, negative, 2, even numbers, perfect squares, big numbers
 */

public class PrimeNumber {
    public boolean isPrime(int n) {
        if (n <= 1) return false;

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if(n%i == 0) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        PrimeNumber primeNumber = new PrimeNumber();

        System.out.println(primeNumber.isPrime(2));            // true
        System.out.println(primeNumber.isPrime(3));            // true
        System.out.println(primeNumber.isPrime(4));            // false
        System.out.println(primeNumber.isPrime(1));            // false
        System.out.println(primeNumber.isPrime(0));            // false
        System.out.println(primeNumber.isPrime(-7));           // false
        System.out.println(primeNumber.isPrime(9));            // false
        System.out.println(primeNumber.isPrime(25));           // false
        System.out.println(primeNumber.isPrime(29));           // true
        System.out.println(primeNumber.isPrime(97));           // true
        System.out.println(primeNumber.isPrime(100));          // false
        System.out.println(primeNumber.isPrime(7919));         // true
        System.out.println(primeNumber.isPrime(2147483647));   // true
    }
}
