public class countdigits {
    public static void main(String[] args) {
        int number = 12345;
        int count = 0;
        // for (; number > 0;) {
        // int digit = number % 10;// 5 /
        // count++;
        // number = number / 10;// 1234
        // }
        // System.out.println(count);
        while (number > 0) {
            int digit = number % 10;
            count++;
            number = number / 10;
        }
        System.out.println(count);
    }
}
