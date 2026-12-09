package JavaProgram;

/*
 * Q: Print patterns using nested loops. Each method takes n (number of rows).
 *   No String.repeat(); use loops only.
 * Edge cases: n = 0 (print nothing), n = 1
 */

public class Patterns {
    public void rightTriangle(int n) {
        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public void invertedTriangle(int n) {
        for(int i = 1; i <= n; i++) {
            for(int j = i; j <= n; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public void numberTriangle(int n) {
        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= i; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }

    public void pyramid(int n) {
        for (int i = 1; i <= n; i++) {
            // Print spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // Print stars
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }


    public void diamond(int n) {

        // Upper half
        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }

        // Lower half
        for (int i = n - 1; i >= 1; i--) {

            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {
        Patterns obj = new Patterns();

        obj.rightTriangle(4);
        System.out.println("--––––––––––––––––––––––––––––––-");
        obj.invertedTriangle(4);
        System.out.println("--––––––––––––––––––––––––––––––-");
        obj.numberTriangle(4);
        System.out.println("--––––––––––––––––––––––––––––––-");
        obj.pyramid(4);
        System.out.println("--––––––––––––––––––––––––––––––-");
        obj.diamond(3);
        System.out.println("--––––––––––––––––––––––––––––––-");
        obj.pyramid(1);    //  *
        System.out.println("--––––––––––––––––––––––––––––––-");
        obj.pyramid(0);    //  (nothing)
        System.out.println("--––––––––––––––––––––––––––––––-");
    }
}
