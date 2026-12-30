public class PlaindromeArray {
    public static void main(String[] args) {
        int array[] = { 121, 45, 7, 1331, 80 };
        int result = getCountofPalindromeNumbers(array);
        System.out.println(result);
    }

    static int getCountofPalindromeNumbers(int[] array) {
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            int originalNumber = array[i];
            int reverse = 0;
            while (array[i] > 0) {
                int digit = 0;
                digit = array[i] % 10;
                array[i] = array[i] / 10;
                reverse = reverse * 10 + digit;
                if (originalNumber == reverse) {
                    count++;
                }
            }
        }
        return count;
    }
}
