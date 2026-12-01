package conditionalStatementsI;

public class LargestNumCheck {

    //this method check largest of two
    public static void LargestOfTwo(int a , int b){

        if(a > b){
            System.out.println(a + " is largest Number...");
        }

        else{
            System.out.println(b +" is a Largest Number...");
        }
    }

    //this method check largest between of two Numbers
    public static void LargestBet3(int a , int b , int c){

        if(a>b && a>c){
            System.out.println(a + " is a largest Number...");
        }

        else if(b > c){
            System.out.println(b + " is a largest Number...");
        }

        else{
            System.out.println(c + " is a Largest Number...");
        }

    }
    public static void main(String[] args){
        //LargestBet3(40,100,30);
        LargestOfTwo(10,100);


    }
}
