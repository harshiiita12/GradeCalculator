import java.util.Scanner;
public class Electricity {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.println("Enter units consumed: ");
            int units = sc.nextInt();

            double bill = 0;

            if (units <= 100) {
                bill = units *5;
            } else if (units <= 200) {
                bill = (100 * 5) + ((units - 100) * 7);
            } else {
                bill = (100 * 5) + (100 * 7) + ((units - 200) * 10);
            }

            if (bill > 2000) {
                bill = bill + (bill * 0.05);
            }
            System.out.println("Final Electricity Bill: " + bill);

            sc.close();
        }

    }

