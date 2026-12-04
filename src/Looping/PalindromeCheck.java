package Looping;

import java.util.Scanner;

public class PalindromeCheck {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int n = sc.nextInt();

        int original = n;
        n = Math.abs(n);
        int reverse = 0;

            while(n > 0){
                int remainder = n % 10;
                reverse = reverse * 10 + remainder;
                n = n / 10;
            }

            //updation
            if(original < 0){
                reverse = -reverse;
            }

         if(reverse == original){
            System.out.println("It is a Palindrome Number : "+original);
        }

        else{
            System.out.println("Not a Palindrome Number : "+original);
        }
    }
}
