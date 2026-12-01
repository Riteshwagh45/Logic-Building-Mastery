package MathAndNumberLogic;

import java.util.Scanner;

//Take a 3-digit number and determine if the middle digit is the largest, smallest, or
//neither
public class MiddleCheck {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a three digit number : ");
        int n = sc.nextInt();

        int a = n%10;
            n = n / 10;
        int b = n%10;
            n = n / 10;
        int c = n;

          if(b > a && b > c){
              System.out.println("Middle element is Largest : "+b);
          }
          else if(b < a && b < c){
              System.out.println("Miiddle is smallest : "+b);
          }
          else{
              System.out.println("Neither : "+b);
          }
    }
}
