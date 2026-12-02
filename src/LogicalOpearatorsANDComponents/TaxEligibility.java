package LogicalOpearatorsANDComponents;
//5. Take income and age, and check if eligible for tax (age > 18 and income > 5 L).

import java.util.Scanner;

public class TaxEligibility {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your Income");
        double income = sc.nextDouble();

        System.out.println("Enter your age ");
        int age = sc.nextInt();

        if((age > 18) && (income > 500000)){
            System.out.println("Your Eligible for Tax");
        }
        else{
            System.out.println("Not Eligible");
        }

    }
}
