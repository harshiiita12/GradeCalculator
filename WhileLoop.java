import java.util.Scanner;
public class WhileLoop {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int luckyNum = 9;
        System.out.println("Guess the lucky number between 1 to 10");
        int guess = 0;
        while(guess != luckyNum){
            System.out.println("enter the number");
            guess = sc.nextInt();
        }
        if(guess == luckyNum){
            System.out.println("you won");
        }else {
            System.out.println("Guess again");
        }

    }
}
