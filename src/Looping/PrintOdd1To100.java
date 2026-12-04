package Looping;

public class PrintOdd1To100 {
    static void main(String[] args) {

        for(int i=1; i<=100; i++){
            if(i % 2 != 0){
                System.out.print(i+" ");
            }
        }
    }
}
