public class SortingAlgorithms {
    public static void main(String[] args) {
        int array[] = { 4, 3, 5, 1, 2 };
        int index = linearSearch(array, 70);
        System.out.println(index);

        int midIndex = binarySearch(array, 70);
        System.out.println(midIndex);

        // bubbleSort(array);

        // selectionSort(array);

        insertionSort(array);
        printElements(array);
    }

    static int linearSearch(int[] array, int target) {
        for (int index = 0; index < array.length; index++) {
            if (array[index] == target) {
                return index;
            }
        }
        return -1;
    }

    static int binarySearch(int[] array, int target) {
        int leftIndex = 0;
        int rightIndex = array.length - 1;
        while (leftIndex <= rightIndex) {
            int midIndex = leftIndex + (rightIndex - leftIndex) / 2;
            if (array[midIndex] == target) {
                return midIndex;
            } else if (array[midIndex] > target) {
                rightIndex = midIndex - 1;
            } else if (array[midIndex] < target) {
                leftIndex = midIndex + 1;
            }
        }
        return -1;
    }

    static void bubbleSort(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - 1 - i; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }

    static void selectionSort(int[] array) {
        for (int i = 0; i < array.length; i++) {
            int minValue = array[i];
            int midIndex = i;
            for (int j = i; j < array.length; j++) {
                if (array[j] < minValue) {
                    minValue = array[j];
                    midIndex = j;
                }
            }
            int temp = array[midIndex];
            array[midIndex] = array[i];
            array[i] = temp;
        }

    }

    static void insertionSort(int[] array) {
        for (int i = 1; i < array.length; i++) {
            int key = array[i];
            int j = i - 1;
            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
    }

    static void printElements(int array[]) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
    }
}
