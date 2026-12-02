//Take 24-hour time (hours and minutes) and print whether it is AM or
package LogicalOpearatorsANDComponents;

import java.util.Scanner;

public class TimeWatch {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Hours:");
        int hours = sc.nextInt();

        System.out.println("Enter Minutes:");
        int min = sc.nextInt();

        if (hours >= 0 && hours <= 23 &&
                min >= 0 && min <= 59) {

            if (hours < 12) {
                System.out.println("It's AM: " + hours + " : " + min);
            }
            else {
                System.out.println("It's PM: " + hours + " : " + min);
            }

        }
        else {
            System.out.println("Invalid time! Please enter valid hours and minutes.");
        }

        sc.close();
    }
}
