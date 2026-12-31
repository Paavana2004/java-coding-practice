public class RecursionPractice {
    public static void main(String[] args) {
        int result = getCountOfOdd(12345);
        System.out.println(result);
        System.out.println();
        getCountOfEvenDigit(result);
        System.out.println(count);

        int power = getPowerOfNumbers(4, 2);
        System.out.println(power);
    }

    static int count = 0;

    static int getCountOfOdd(int n) {
        if (n <= 0) {
            return 0;

        }
        int digit = n % 10;
        count++;
        getCountOfOdd(n / 10);
        return count;
    }

    static void getCountOfEvenDigit(int n) {
        if (n <= 0) {
            return;
        }
        int count = 0;
        int digit = n % 10;
        if (digit % 2 == 0) {
            count++;
        }
        getCountOfEvenDigit(n / 10);
    }

    static int getPowerOfNumbers(int n, int base) {
        if (n <= 0) {
            return 1;
        }

        return base * getPowerOfNumbers(n - 1, base);
    }
}
