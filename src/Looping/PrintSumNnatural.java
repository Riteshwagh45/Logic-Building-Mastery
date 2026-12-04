package Looping;
//Print the sum of first n natural numbers

import java.util.Scanner;

public class PrintSumNnatural {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int n = sc.nextInt();

         int sum = 0;
        for(int i=1; i<=n; i++){
            sum = sum + i;
        }

        System.out.println("Total sum is : "+sum);
    }
}
