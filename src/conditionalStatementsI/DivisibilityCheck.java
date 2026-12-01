package conditionalStatementsI;

import java.util.Scanner;

public class DivisibilityCheck {

    public static void CheckNumDivided5And3(int n){
        if(n % 5 == 0 && n % 3 == 0){
            System.out.println(n + " is divisible 5 and 3 ");
        }

        else{
            System.out.println(n + "not divisible by 5 and 3 ");
        }

    }

    public static void checkNumDivisible5(int n ){
        if(n % 5 == 0){
            System.out.println( n +" is divisible 5: ");
        }
        else{
            System.out.println(n+ " Not divisible by 5");
        }

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number...");
        int n = sc.nextInt();

        checkNumDivisible5(n);
        CheckNumDivided5And3(n);

    }
}
