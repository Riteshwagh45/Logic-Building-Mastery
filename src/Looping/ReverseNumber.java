package Looping;

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Number: ");
        int n = sc.nextInt();

        int original = n;
        n = Math.abs(n);

        int reverse = 0;

        while (n > 0) {
            int remainder = n % 10;
            reverse = reverse * 10 + remainder;
            n = n / 10;
        }

        // Restore negative sign
        if (original < 0) {
            reverse = -reverse;
        }

        System.out.println("Original Number is: " + original);
        System.out.println("After Reverse: " + reverse);

        sc.close();
    }
}