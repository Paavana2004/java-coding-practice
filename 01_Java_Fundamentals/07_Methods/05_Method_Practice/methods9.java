public class methods9 {
    // static
    void countNumbers(int number) {
        int count = 0;
        for (; number > 0;) {
            int digit = number % 10;
            count++;
            number = number / 10;
        }
        System.out.println(count);
    }

    int countingNumbers(int number) {
        int count = 0;
        for (; number > 0;) {
            int digit = number % 10;
            count++;
            number = number / 10;
        }
        return count;
    }

    public static void main(String[] args) {
        methods9 m = new methods9();
        m.countNumbers(12345);
        int s = m.countingNumbers(54321);
        System.out.println(s);
    }
}
