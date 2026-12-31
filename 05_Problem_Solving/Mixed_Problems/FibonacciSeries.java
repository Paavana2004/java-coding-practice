import java.util.Arrays;

public class FibonacciSeries {
    public static void main(String[] args) {

        System.out.println("--------Fibonacci Series Using Bottom Up--------");
        int fibonacciOfN = fibonacciSeries(6);
        System.out.println("The Fibonacci of n : " + fibonacciOfN);
        System.out.println("-----------------------------------------------");

        System.out.println();

        System.out.println("--------Climbing Stairs Using Bottom Up--------");
        int numberOfWays = findWaysToClimbStairs(5);
        System.out.println("Number of Ways to climb stairs are : " + numberOfWays);
        System.out.println("-----------------------------------------------");

        System.out.println();

        duplicateValues();

        System.out.println();

        duplicateValuesAdvanced();

        // printDuplicateinPlace();

        System.out.println();

        missingNumbers();

        String word1 = "listen";
        String word2 = "silent";

        boolean answer = anagram(word1, word2);
        System.out.println(answer);

        boolean answer1 = anagram(word1, word2);
        System.out.println(answer1);
    }

    static int fibonacciSeries(int n) {
        int[] array = new int[n + 1];
        array[0] = 0;
        array[1] = 1;

        if (n < 0) {
            System.out.println("Invalid Number.");
            return -1;
        }
        for (int i = 2; i < array.length; i++) {
            array[i] = array[i - 1] + array[i - 2];
        }
        int fibonacciOfN = array[n];
        return fibonacciOfN;
    }

    static int findWaysToClimbStairs(int steps) {
        int array[] = new int[steps + 1];
        array[0] = 1;// when there is no steps to make code accuracy make it one
        array[1] = 1;
        for (int i = 2; i <= steps; i++) {
            array[i] = array[i - 1] + array[i - 2];
        }
        int numberOfWays = array[steps];
        return numberOfWays;
    }

    static void duplicateValues() {
        int array1[] = { 1, 3, 2, 3, 2 };
        int array2[] = new int[array1.length];

        int j = 0;
        for (int i = 0; i < array1.length; i++) {
            j = array1[i];
            array2[j] = array2[j] + 1;
        }
        for (int i = 0; i < array2.length; i++) {
            if (array2[i] > 1) {
                System.out.print(i + " ");
            }
        }
    }

    static void duplicateValuesAdvanced() {
        int array1[] = { 1, 3, 2, 3, 2 };
        boolean[] array2 = new boolean[array1.length + 1];

        for (int i = 0; i < array1.length; i++) {

            if (array2[array1[i]] == true) {
                System.out.print(array1[i] + " ");
            } else {
                array2[array1[i]] = true;
            }
        }
    }

    static void printDuplicateinPlace() {
        int array[] = { 1, 3, 2, 3, 2 };
        for (int i = 0; i < array.length; i++) {
            if (array[i] < 0) {
                // positive mad de
            }
            int j = array[i];
            array[j] = array[j] * -1;
        }
    }

    static void missingNumbers() {
        int array[] = { 1, 2, 3, 5 };
        int value = 0;
        int n = 6;
        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            sum = sum + array[i];
        }
        for (int i = 0; i < n; i++) {
            value = value + i;
        }

        int difference = value - sum;
        System.out.println(difference);

    }

    static boolean anagram(String word1, String word2) {
        char[] array1 = word1.toCharArray();
        char[] array2 = word2.toCharArray();
        if (word1.length() != word2.length()) {
            return false;
        }
        Arrays.sort(array1);
        Arrays.sort(array2);
        for (int i = 0; i < array1.length; i++) {
            if (array1[i] != array2[i]) {
                return false;
            }
        }
        return true;
    }

    static boolean anagramFrequency(String word1, String word2) {
        if (word1.length() != word2.length()) {
            return false;
        }

        char[] array1 = word1.toCharArray();
        char[] array2 = word2.toCharArray();

        int array3[] = new int[26];
        int array4[] = new int[26];

        for (int i = 0; i < array1.length; i++) {
            int j = array1[i] - 'a';
            array3[j] = array3[j] + 1;

            int k = array2[i] - 'a';
            array4[k] = array4[k] + 1;
        }

        for (int i = 0; i < array3.length; i++) {
            if (array3[i] != array4[i]) {
                return false;
            }
        }
        return true;
    }

    static boolean anagramFrequencyWithArray(String word1, String word2) {
        if (word1.length() != word2.length()) {
            return false;
        }
        char[] array1 = word1.toCharArray();
        char[] array2 = word2.toCharArray();

        int array[] = new int[26];

        for (int i = 0; i < array1.length; i++) {
            int 
        }
    }
}