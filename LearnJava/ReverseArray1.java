import java.util.Arrays;

public class ReverseArray1 {
    public static void main(String[] args) {
        // int[] array = { 10, 20, 30, 40, 50, 60, 70 };
        int array[] = { 0, 6, 0, 0, 4, 0, 9 };
        /*
         * reverseArray(array);
         * display(array);
         */

        int[] res = moveZeroes(array);
        display(res);

        System.out.println();

        int[] arr = moveNegativeElements();
        display(arr);

        System.out.println();

        int[] result = moveAllEvensBefore();
        display(result);

        System.out.println();

        int[] leftRotated = rotateArrayFromLeftWithOnePosition();
        display(leftRotated);

        System.out.println();

        int[] rightRotated = rotateArrayFromrightWithOnePosition();
        display(rightRotated);

        System.out.println();

        int[] kPosition = rotateArrayFromLeftWithKPosition(2);
        display(kPosition);

        System.out.println();

        int duplicate[] = removeDuplicates();
        display(duplicate);

        System.out.println();

        int merged[] = mergeTwoSortedArray();
        display(merged);

        System.out.println();

        int removeElement = removeElement(2);
        System.out.println(removeElement);
    }

    static void reverseArray(int[] array) {
        int leftIndex = 0;
        int rightIndex = array.length - 1;
        while (leftIndex < rightIndex) {
            int temp = array[leftIndex];
            array[leftIndex] = array[rightIndex];
            array[rightIndex] = temp;

            leftIndex++;
            rightIndex--;
        }
    }

    static void display(int array[]) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
    }

    static int[] moveZeroes(int[] array) {
        int readIndex = 0;
        int writeIndex = 0;
        while (readIndex < array.length) {
            if (array[readIndex] > 0) {
                array[writeIndex] = array[readIndex];
                writeIndex++;
            }
            readIndex++;
        }
        for (int i = writeIndex; i < array.length; i++) {
            array[i] = 0;
        }
        return array;
    }

    static int[] moveNegativeElements() {
        int[] array = { -1, -2, -3, 4, 5 };
        int readIndex = 0;
        int writeIndex = 0;
        while (readIndex < array.length) {
            if (array[readIndex] < 0) {
                int temp = array[writeIndex];
                array[writeIndex] = array[readIndex];
                array[readIndex] = temp;
                writeIndex++;
            }
            readIndex++;
        }
        return array;
    }

    static int[] moveAllEvensBefore() {
        int array[] = { 1, 2, 3, 4, 5 };
        int readIndex = 0;
        int writeIndex = 0;
        while (readIndex < array.length) {
            if (array[readIndex] % 2 == 0) {
                int temp = array[writeIndex];
                array[writeIndex] = array[readIndex];
                array[readIndex] = temp;
                writeIndex++;
            }
            readIndex++;
        }
        return array;
    }

    static int[] rotateArrayFromLeftWithOnePosition() {
        int array[] = { 1, 2, 3, 4, 5 };
        int key = array[0];
        int readIndex = 1;
        while (readIndex < array.length) {
            array[readIndex - 1] = array[readIndex];
            readIndex++;
        }
        array[readIndex - 1] = key;
        return array;
    }

    static int[] rotateArrayFromrightWithOnePosition() {
        int array[] = { 1, 2, 3, 4, 5 };
        int key = array[array.length - 1];
        int readIndex = array.length - 1 - 1;
        while (readIndex >= 0) {
            array[readIndex + 1] = array[readIndex];
            readIndex--;
        }
        array[readIndex + 1] = key;
        return array;
    }

    static int[] rotateArrayFromLeftWithKPosition(int k) {
        int[] array = { 1, 2, 3, 4, 5 };
        for (int i = 0; i < k; i++) {
            int key = array[0];
            int readIndex = 1;
            while (readIndex < array.length) {
                array[readIndex - 1] = array[readIndex];
                readIndex++;
            }
            array[readIndex - 1] = key;
        }
        return array;
    }

    static int[] removeDuplicates() {
        int array[] = { 1, 1, 2, 2, 2, 3, 4, 4, 5 };
        int result[] = new int[array.length];
        int writeIndex = 0;
        for (int i = 0; i < array.length; i++) {
            boolean isFound = false;
            for (int k = i - 1; k >= 0; k--) {
                if (array[i] == array[k]) {

                    isFound = true;
                    break;
                }
            }
            if (isFound) {
                continue;
            }

            result[writeIndex] = array[i];
            writeIndex++;

        }
        return Arrays.copyOf(result, writeIndex);
    }

    static int[] mergeTwoSortedArray() {
        int array1[] = { 2, 4, 6 };
        int array2[] = { 1, 3, 5 };
        int result[] = new int[array1.length + array2.length];
        int i = 0;
        int j = 0;
        int writeIndex = 0;
        while (i < array1.length && j < array2.length) {
            if (array1[i] < array2[j]) {
                result[writeIndex] = array1[i];
                writeIndex++;
                i++;
            } else {
                result[writeIndex] = array2[j];
                writeIndex++;
                j++;
            }
        }
        while (i < array1.length) {
            result[writeIndex] = array1[i];
            writeIndex++;
            i++;
        }
        while (j < array2.length) {
            result[writeIndex] = array2[j];
            writeIndex++;
            j++;
        }
        return result;
    }

    static int removeElement(int val) {
        int array[] = { 0, 1, 2, 2, 3, 0, 4, 2 };
        int leftIndex = 0;
        int writeIndex = array.length - 1;
        int count = 0;
        while (leftIndex <= writeIndex) {
            if (array[writeIndex] == val) {
                writeIndex--;
            } else if (array[leftIndex] == val) {
                int temp = array[leftIndex];
                array[leftIndex] = array[writeIndex];
                array[writeIndex] = temp;
                leftIndex++;
                writeIndex--;
            }
        }
        for (int i = 0; i <= writeIndex; i++) {
            count++;
        }
        return count;
    }
}
