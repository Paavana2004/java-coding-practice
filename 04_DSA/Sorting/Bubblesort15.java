import java.util.Arrays;

public class Bubblesort15 {
    public static void main(String[] args) {
        int array[] = { 5, 3, 2, 1, 4, -1, 7, 6 };
        /*
         * int result[] = bubbleSort(array);
         * System.out.println(Arrays.toString(result));
         */

        /*
         * int result1[] = bubbleSort08(array);
         * System.out.println(Arrays.toString(result1));
         */

        int array2[] = selectionSort(array);
        System.out.println(Arrays.toString(array2));

        String word = reverseVowels();
        System.out.println(word);
    }

    static int[] bubbleSort(int[] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length - 1 - i; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j + 1];
                    array[j + 1] = array[j];
                    array[j] = temp;
                }
            }
        }
        return array;
    }

    static int[] bubbleSort08(int array[]) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length - 1 - i; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j + 1];
                    array[j + 1] = array[j];
                    array[j] = temp;
                }
            }
        }
        return array;
    }

    static int[] selectionSort(int[] array) {
        for (int i = 0; i < array.length; i++) {
            int minimum = Integer.MAX_VALUE;
            int minIndex = 0;
            for (int j = i; j < array.length; j++) {
                if (array[j] < minimum) {
                    minimum = array[j];
                    minIndex = j;
                }
            }
            int temp = array[i];
            array[i] = array[minIndex];
            array[minIndex] = temp;
        }
        return array;
    }

    static String reverseVowels() {
        String word1 = "Beautiful";
        word1 = word1.toLowerCase();
        char[] array = word1.toCharArray();
        int left = 0;
        int right = array.length - 1;
        while (left < right) {
            if (array[left] != 'a' && array[left] != 'e' && array[left] != 'i' && array[left] != 'o'
                    && array[left] != 'u') {
                left++;
            }
            if (array[right] != 'a' && array[right] != 'e' && array[right] != 'i' && array[right] != 'o'
                    && array[right] != 'u') {
                right--;
            }
            char temp = array[left];
            array[left] = array[right];
            array[right] = temp;
            left++;
            right--;
        }
        String newWord = new String(array);

        return newWord;
    }
}
