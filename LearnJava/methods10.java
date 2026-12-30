public class methods10 {
    // static
    void palindrome(int original_number) {
        int reverse = 0;
        int original = original_number;
        for (; original_number > 0;) {
            int digit = original_number % 10;
            reverse = reverse * 10 + digit;
            original_number = original_number / 10;

        }
        if (original == reverse) {
            System.out.println("This ia palindrome.");
        } else {
            System.out.println("This is not a palindrome.");
        }
    }

    boolean palindromeNumber(int original_number) {
        int reverse = 0;
        int original = original_number;

        for (; original_number > 0;) {
            int digit = original_number % 10;
            reverse = reverse * 10 + digit;
            original_number = original_number / 10;

        }
        if (original == reverse) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        methods10 m = new methods10();
        m.palindrome(121);
        boolean s = m.palindromeNumber(123);
        System.out.println(s);
    }
}
