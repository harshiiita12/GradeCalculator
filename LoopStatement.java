//loop- to execute a block of code repeatedly as long as a specified condition is true
public class LoopStatement {
    public static void main(String[] args) {
        // for loop -  when you know the number of repetition
        // print number from 1 to 10

        for(int i = 1; i<=10; i++){
            System.out.println(i);
        }

        // print even number only from 1 to 10

        for(int i = 1; i<=10; i++) {
            if( i % 2 == 0) {
                System.out.println(i);
            }
        }
        // another method

        for(int i=0; i<10; i=i+2){
            System.out.println(i);
        }

        //print odd number from 1 to 10

        for(int i=1; i<10; i=i+2) {
            System.out.println(i);
        }

        // while loop-When you don't know the number of iteration in advance
        // print number from 1 to 5

        int i=1;

        while( i<=5){
            System.out.println(i);
            i++;

        }

    }

}
