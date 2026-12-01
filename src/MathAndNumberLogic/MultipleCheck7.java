package MathAndNumberLogic;

import java.util.Scanner;

//5. Check if a number is a multiple of 7 or ends with 7.
public class MultipleCheck7 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int n = sc.nextInt();
        int temp = n % 10;

        if((n % 7 == 0) || (temp == 7)){
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }
    }
}
