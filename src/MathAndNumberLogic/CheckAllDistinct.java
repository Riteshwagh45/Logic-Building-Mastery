//Take a 3-digit number and check if all digits are distinct
package MathAndNumberLogic;

import java.util.Scanner;

public class CheckAllDistinct {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Three digit number:");
        int n = sc.nextInt();

        boolean isDist = true;

        while (n > 0) {

            int temp1 = n % 10;
            n = n / 10;

            int tempn = n;

            while (tempn > 0) {

                int temp2 = tempn % 10;

                if (temp1 == temp2) {
                    isDist = false;
                    break;
                }

                tempn = tempn / 10;
            }

            if (!isDist) {
                break;
            }
        }

        if (isDist) {
            System.out.println("All digits are Distinct");
        } else {
            System.out.println("Digits are not Distinct");
        }

        sc.close();
    }
}
