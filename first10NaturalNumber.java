public class first10NaturalNumber {
    public static void main(String[] args) {
        int sum = 0;
        int i = 1;

        while(i <= 10) {
            sum = sum + i;
            i++;
        }
        System.out.println("sum of first 10 natural numbers = " + sum);
    }
}
