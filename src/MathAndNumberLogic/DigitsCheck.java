
package MathAndNumberLogic;
//4. Check whether a given integer is single-digit, double-digit, or multi-digit.
import java.util.Scanner;

public class DigitsCheck {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Number:");
        int n = sc.nextInt();

        n = Math.abs(n);

        int count = 0;

        if (n == 0) {
            count = 1;
        }
        else {
            while (n > 0) {
                count++;
                n = n / 10;
            }
        }

        if (count == 1) {
            System.out.println("Single-Digit Number...");
        }
        else if (count == 2) {
            System.out.println("Double-Digit Number...");
        }
        else {
            System.out.println("Multi-Digit Number...");
        }

        sc.close();
    }
}
