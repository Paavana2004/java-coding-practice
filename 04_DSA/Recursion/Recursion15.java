public class Recursion15 {
    public static void main(String[] args) {
        // printNumbersIncre(5);
        int val = fibonacciSeries(5);
        System.out.println(val);

        int n = 3;
        int memo[] = new int[5 + 1];
        for (int i = 0; i < memo.length; i++) {
            memo[i] = -1;
        }
        System.out.println(fibonacciSeriesWithMemo(n, memo));

        System.out.println();

        int steps = stairCase(3);
        System.out.println("We can climb Stairs as " + steps + " ways.");

        int step = 3;
        int[] stepsinStairCase = new int[step + 1];
        for (int i = 0; i < stepsinStairCase.length; i++) {
            stepsinStairCase[i] = -1;
        }
        int choices = stairCasewithMemo(step, stepsinStairCase);
        System.out.println(choices);

        int coins[] = { 1, 3, 4 };
        int value = coins(coins, 5);
        System.out.println(value);
    }

    public static void printNumbersIncre(int max) {
        // Termination condition
        if (max == -1) {
            return;
        }

        // Logic to handle the current data
        System.out.println(max);

        // Recursive call
        printNumbersIncre(max - 1);
    }

    // Without Memoization
    static int fibonacciSeries(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        int value1 = fibonacciSeries(n - 1);
        int value2 = fibonacciSeries(n - 2);
        int result = value1 + value2;
        return result;
    }

    // With Memoization
    static int fibonacciSeriesWithMemo(int n, int[] memo) {
        if (n <= 1) {
            return n;
        }

        // If we know the results - return it from memory
        if (memo[n] != -1) {
            return memo[n];
        }

        int value1 = fibonacciSeriesWithMemo(n - 1, memo);
        int value2 = fibonacciSeriesWithMemo(n - 2, memo);
        int result = value1 + value2;
        memo[n] = result;// save the combined answer
        return memo[n];
    }

    static int stairCase(int step) {
        if (step <= 1) {
            return 1;
        }
        int stairCaseOfChoice1 = stairCase(step - 1);
        int stairCaseOfChoice2 = stairCase(step - 2);

        int result = stairCaseOfChoice1 + stairCaseOfChoice2;

        return result;
    }

    static int stairCasewithMemo(int step, int[] memo) {
        if (step <= 1) {
            return 1;
        }
        if (memo[step] != -1) {
            return memo[step];
        }
        int stairCaseOfChoice1 = stairCasewithMemo(step - 1, memo);
        int stairCaseOfChoice2 = stairCasewithMemo(step - 2, memo);

        int result = stairCaseOfChoice1 + stairCaseOfChoice2;
        memo[step] = result;
        return memo[step];
    }

    static int coins(int[] coins, int amount) {
        if (amount == 0) {
            return 0;
        }
        if (amount < 0) {
            return Integer.MAX_VALUE;
        }

        int fewCoin = Integer.MAX_VALUE;
        for (int coin : coins) {
            int coinForRest = coins(coins, amount - coin);
            if (coinForRest != Integer.MAX_VALUE) {
                int coinIfLastIsThis = coinForRest + 1;
                fewCoin = Math.min(fewCoin, coinIfLastIsThis);
            }
        }
        return fewCoin;
    }
}
