package conditionalStatementsI;

import java.util.Scanner;

public class MultipleEachOther {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers:");

        int n1 = sc.nextInt();
        int n2 = sc.nextInt();

        if (n1 == 0 || n2 == 0) {
            System.out.println("False");
        } else if (n1 % n2 == 0 || n2 % n1 == 0) {
            System.out.println("True");
        } else {
            System.out.println("False");
        }

        sc.close();
    }
}