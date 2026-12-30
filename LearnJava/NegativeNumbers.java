import java.util.Arrays;

public class NegativeNumbers {
    public static void main(String[] args) {
        int array[] = { 1, 4, -3, 2, -1 };
        /*
         * int result = getFirstNegativeNumber(array);
         * System.out.println(result);
         * 
         * int result1 = getLastPositiveNumber(array);
         * System.out.println(result1);
         */
        /*
         * int array1[] = { 4, 6, 2, 7, 9, 7, 1 };
         * 
         * 
         * int result2 = getLastOccurrenceOfElement(array1, 7);
         * System.out.println(result2);
         */

        int array2[] = { 18, 5, 27, 51, 2, 31 };
        displayElementsGreaterThanValue(array2, 15);

        /*
         * int result3[] = reverseAndStoreArrayElements(array);
         * System.out.println(Arrays.toString(result3));
         */

        int array3[] = { 17, 18, 5, 4, 6, 1 };
        int answer[] = replaceNumberswithGreater(array3, array3[0]);
        System.out.println(Arrays.toString(answer));
    }

    static int getFirstNegativeNumber(int[] array) {

        for (int i = array.length - 1; i > 0; i--) {
            if (array[i] < 0) {
                return i;
            }
        }
        return -1;
    }

    static int getLastPositiveNumber(int[] array) {
        int index = 0;
        for (int i = array.length - 1; i >= 0; i--) {
            if (array[i] > 0) {
                index = array[i];
            }
        }
        return index;
    }

    static int getLastOccurrenceOfElement(int array1[], int key) {
        int index = 0;
        for (int i = array1.length - 1; i >= 0; i--) {
            if (key == array1[i]) {
                index = i;
            }
        }
        return index;
    }

    static void displayElementsGreaterThanValue(int[] array2, int value) {
        for (int i = array2.length - 1; i >= 0; i--) {
            if (array2[i] >= value) {
                System.out.println(array2[i]);
            }
        }
    }

    static int[] reverseAndStoreArrayElements(int[] array) {
        int temp[] = new int[array.length];
        int index = 0;
        for (int i = array.length - 1; i >= 0; i--) {
            temp[index] = array[i];
            index++;
        }
        return temp;
    }

    static int[] replaceNumberswithGreater(int[] array3, int value) {
        for (int i = array3.length - 1; i > 0; i--) {
            if (array3[i] > array3[i - 1]) {
                array3[i - 1] = array3[i];
            }
        }
        return array3;
    }
}
