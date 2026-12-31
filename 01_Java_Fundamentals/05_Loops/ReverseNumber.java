public class ReverseNumber {
    public static void main(String[] args) {
        int number = 12345;
        int reverse = 0;
        while (number > 0) {

            int digit = number % 10;
            number = number / 10;
            reverse = reverse * 10 + digit;

        }
        System.out.println(reverse);

    }
}

