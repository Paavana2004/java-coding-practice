public class Palindromecount {
    public static void main(String[] args) {
        int array[] = { 121, 45, 7, 1331, 80 };
        int result = getPalindromeCount(array);
        System.out.println(result);
    }

    static int getPalindromeCount(int[] array) {
        int count = 0;

        for (int i = 0; i < array.length; i++) {
            int number = array[i];
            int originalNumber = number;
            int reverse = 0;
            while (number > 0) {
                int digit = number % 10;
                number = number / 10;
                reverse = reverse * 10 + digit;

            }
            if (reverse == originalNumber) {
                count++;
            }
        }
        return count;
    }
}
