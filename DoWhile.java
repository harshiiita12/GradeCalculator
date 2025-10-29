import java.util.Scanner;
public class DoWhile {
    public static void main(String[] args) {

       // int i=20;
        Scanner sc =  new Scanner(System.in);
        String password;

        do {
            System.out.println("enter password");
            password = sc.nextLine();
          //  i++;
        }while(!password.equals("abcHello"));

        System.out.println("Access");
    }
}

// find the sum of first 10 natural number
// keep asking a user to enter a number until they enter 0, then print the sum of entered numbers

