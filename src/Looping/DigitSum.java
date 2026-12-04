package Looping;

import java.util.Scanner;

public class DigitSum {
    static void main(String[] args) {
        int n = 121;
        int sum = 0;

        while(n > 0){
            int rem = n % 10;
            sum+= rem;
            n = n / 10;
        }
        System.out.println(sum);
    }
}
