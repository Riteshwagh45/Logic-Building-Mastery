package conditionalStatementsI;

import java.util.Scanner;

public class NumPosNegZeroCheck {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Number: ");
        int n = sc.nextInt();

        if(n > 0){
            System.out.println("positive Number...");
        }

        else if(n < 0){
            System.out.println("Negative Number...");
        }

        else{
            System.out.println("Zero...");
        }
    }
}
