package MathAndNumberLogic;

import java.util.Scanner;

//Take a 4-digit number and check if the first and last digits are equal
public class FirstLastCheck {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter a 4 digit Number : ");
       int n = sc.nextInt();

       int lastElement = n % 10;

       int firstElement = n/1000;

       if(firstElement != lastElement){
           System.out.println("Not equals");
       }
       else{
           System.out.println("Equals");
       }
    }
}
