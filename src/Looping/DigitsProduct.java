package Looping;
//. Print the product of digits of a given number.

import java.util.Scanner;

public class DigitsProduct {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int n = sc.nextInt();
        int original = n;

        Math.abs(n);
        int product = 1;

        //edge cases if n = 0;
        if (n == 0) {
            product = 0;
        }

        else {
            while (n > 0) {
                int temp = n % 10;
                product = product * temp;
                n = n / 10;
            }
        }
            System.out.println("Product of this Digits "+original+ " is : "+product);
        }
}
