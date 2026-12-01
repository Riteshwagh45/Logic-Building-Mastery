package conditionalStatementsI;

import java.util.Scanner;

public class HoursDay {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the hour (0-23):");
        int hours = sc.nextInt();

        if (hours < 0 || hours > 23) {
            System.out.println("Invalid hour! Please enter a value between 0 and 23.");
        } else if (hours >= 5 && hours < 12) {
            System.out.println("Good Morning");
        } else if (hours >= 12 && hours < 17) {
            System.out.println("Good Afternoon");
        } else if (hours >= 17 && hours < 21) {
            System.out.println("Good Evening");
        } else {
            // Covers 21 to 23 (9 PM - 11 PM) AND 0 to 4 (12 AM - 4 AM)
            System.out.println("Good Night...!");
        }

        sc.close();
    }
}