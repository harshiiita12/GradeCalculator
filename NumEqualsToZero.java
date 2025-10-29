import java.util.Scanner;
public class NumEqualsToZero {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number, 0 to stop:");
        int num;
        int sum=0;

        do{
            num=sc.nextInt();
            sum+=num;
            if(num!=0){
                System.out.print("Enter again:");}
        }while(num!=0);

        System.out.println("Sum of the entered number:"+sum);

    }

}