public class Function {

        public static int addNumbers(int a, int b) {
            int sum = a + b;
            System.out.println("Sum of numbers:");
            return sum;
        }

        public static void main(String[] args) {
            System.out.println("Learning Function");
            int result = addNumbers(10, 20);
            System.out.println(result);
        }
}
