public class fandl {
    public static void main(String[] args) {
        int number = 12345;
        while (number > 0) {
            int digit = number % 10;
            number = number / 10;

            if (digit == 5) {
                System.out.println("Last digit : " + digit);
            } else if (digit == 1) {
                System.out.println("First digit : " + digit);
            }
        }
    }
}
