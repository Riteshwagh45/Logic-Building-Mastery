package conditionalStatementsI;

import java.util.Scanner;

public class VotingElegibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your Age:");
        int age = sc.nextInt();

        if (age <= 0) {
            System.out.println("Invalid Age");
        } else if (age >= 18) {
            System.out.println("You can vote");
        } else {
            System.out.println("You are not eligible for voting, sorry....");
        }

        sc.close();
    }
}