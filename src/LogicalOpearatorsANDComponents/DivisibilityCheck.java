package LogicalOpearatorsANDComponents;
//Take a number and print “Fizz” if divisible by 3, “Buzz” if divisible by 5, and
//“FizzBuzz” if divisible by both

import java.util.Scanner;

public class DivisibilityCheck {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n = sc.nextInt();

         if((n % 3 == 0) && (n % 5 == 0)){
            System.out.println("FizzBuzz");
        }
         else if(n % 3 == 0){
            System.out.println("FIZZ");
        }
         else if(n % 5 == 0){
            System.out.println("BUZZ");
        }
         else{
             System.out.println("Neither....");
         }
    }
}
