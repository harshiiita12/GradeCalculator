public class SumOfNumbers {
    static int findSum(int n) {
        if (n == 1) {
             return 1;
        } else {
            return n + findSum(n - 1);
        }

    }

    public static void main(String[] args) {
        int n = 5;
        int result = findSum(n);
        System.out.println("Sum od first " + n + " numbers is: " + result);
    }


}
