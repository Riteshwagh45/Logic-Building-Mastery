package Practice;

import java.util.Scanner;

public class practice{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a two numbers :");

        char ch = sc.next().charAt(0);

        if(ch == 'a' || ch == 'e' || ch == 'o' || ch == 'u'){
            System.out.println("Its vovel");
        }
        else{
            System.out.println("consecuitive");
        }

    }
}
