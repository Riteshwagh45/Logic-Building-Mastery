package conditionalStatementsI;

import java.util.Scanner;

public class CalculatGrades {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Marks...");
        int marks = sc.nextInt();

            if( marks <= 100 && marks >= 90){
                System.out.println("Grade : 'O'");
            }
            else if(marks <= 89 && marks >= 70){
                System.out.println("Grade : 'A'");
            }
            else if(marks <= 69 && marks >= 50){
                System.out.println("Greade : 'B");
            }
            else if(marks <= 49 && marks >= 40){
                System.out.println("Grade : 'c");
            }
            else if(marks <= 39 && marks >= 35){
                System.out.println("Grade 'D");
            }
            else {
                System.out.println("Sorry your fails");
            }

    }
}
