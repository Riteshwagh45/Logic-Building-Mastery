
package LogicalOpearatorsANDComponents;

import java.util.Scanner;
////1. Take a character and check if it is a letter, a digit, or neither.

public class CheckCharacter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a character:");
        char ch = sc.next().charAt(0);

        if ((ch >= 'a' && ch <= 'z') ||
                (ch >= 'A' && ch <= 'Z')) {

            System.out.println("Letter");
        }
        else if (ch >= '0' && ch <= '9') {

            System.out.println("Digit");
        }
        else {
            System.out.println("Neither");
        }

        sc.close();
    }
}
