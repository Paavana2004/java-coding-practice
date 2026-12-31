public class Recursion3 {
    public static void main(String[] args) {
        // function(1);
        // function1(5);
        // function2(5);
        // System.out.println(count);

        // function3(12345);
        // System.out.println(reverse);

        // sumOfEven(123456);
        // System.out.println(sum);

        int result = moneyTracker(1);
        System.out.println(result);
    }

    static int sum = 0;

    static void sumOfEven(int n) {
        if (n <= 0) {
            return;
        }

        int digit = n % 10;
        if (digit % 2 == 0) {
            sum = sum + digit;
        }
        sumOfEven(n / 10);

    }

    static int sum1 = 0;

    static int moneyTracker(int n) {
        if (n > 5) {
            return 0;
        }
        moneyTracker(n + 1);
        sum = sum + n * 10;

        return sum;
    }

    static void function(int n) {
        if (n <= 5) {
            System.out.println(n);
            function(n + 1);
        }
    }

    static void function1(int n) {
        if (n > 0) {

            System.out.println(n);
            function1(n - 1);

        }
    }

    static int count = 0;

    static void function2(int n) {
        if (n == 0) {
            return;
        }
        count++;
        function2(n - 1);
    }

    static int reverse = 0;

    static void function3(int n) {

        if (n == 0) {
            return;
        }
        reverse = reverse * 10 + n % 10;
        function3(n / 10);

    }
}
