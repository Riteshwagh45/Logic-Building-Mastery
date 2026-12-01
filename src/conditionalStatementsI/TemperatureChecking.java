package conditionalStatementsI;

import java.util.Scanner;

public class TemperatureChecking {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a temperature ");
        int n = sc.nextInt();

        if(n <= 10){
            System.out.println("Cold");
        }
        else if(n > 10 && n <= 25){
            System.out.println("Warm");

        }

        else{
            System.out.println("Hot");
        }
    }
}
