
package conditionalStatementsI;

import java.util.Scanner;

public class BothNumbersEvenOdd {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter two numbers:");

        int n1 = sc.nextInt();
        int n2 = sc.nextInt();

        if (n1 % 2 == 0 && n2 % 2 == 0) {
            System.out.println("Both are Even");
        }
        else if (n1 % 2 != 0 && n2 % 2 != 0) {
            System.out.println("Both are Odd");
        }
        else {
            System.out.println("One is Even and One is Odd");
        }

        sc.close();
    }
}
