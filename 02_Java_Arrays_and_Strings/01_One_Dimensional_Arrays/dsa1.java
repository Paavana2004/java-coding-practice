public class dsa1 {
    public static void main(String[] args) {
        int[] array = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };

        printLefttoRight(array);
        System.out.println();

        printRighttoLeft(array);
        System.out.println();

        twoPointersApproach(array);
        System.out.println();

        printElementsfromMiddleforEven(array);
        System.out.println();

        printElementsfromMiddleforOdd(array);
        System.out.println();

        printElementsfromMiddleforEvenorOdd(array);
    }

    static void printLefttoRight(int[] array) {

        System.out.println("Array from Left to Right : ");

        // for (int i = array.length; i >= 0; i--) {
        for (int i = 0; i < array.length; i++) {

            System.out.print(array[i] + " ");
            if (i < array.length - 1) {
                System.out.print("==> ");
            }
        }

    }

    static void printRighttoLeft(int array[]) {

        System.out.println("Array from Right to left : ");

        for (int i = array.length - 1; i >= 0; i--) {
            System.out.print(array[i]);
            if (i > 0) {
                System.out.print(" ==> ");
            }
        }
    }

    static void twoPointersApproach(int array[]) {
        System.out.println("Two pointer Aaproach From Left one pointer and Right one pointer :");
        int leftindex = 0;
        int rightindex = array.length - 1;
        while (leftindex <= rightindex) {
            System.out.println("Left " + array[leftindex] + " Right " + array[rightindex]);

            leftindex++;
            rightindex--;
        }
    }

    static void printElementsfromMiddleforEven(int array[]) {
        int rightIndex = array.length / 2;
        int leftIndex = rightIndex - 1;

        while (leftIndex >= 0 && rightIndex < array.length) {
            System.out.println("Left :" + array[leftIndex] + " Right :" + array[rightIndex]);
            leftIndex--;
            rightIndex++;
        }
    }

    static void printElementsfromMiddleforOdd(int array[]) {
        int rightIndex = array.length / 2;
        int leftIndex = rightIndex;

        while (leftIndex >= 0 && rightIndex < array.length) {
            System.out.print("Left :" + array[leftIndex]);

            if (leftIndex != rightIndex) {
                System.out.print("Right :" + array[rightIndex]);
            }
            System.out.println();
            leftIndex--;
            rightIndex++;
        }
    }

    static void printElementsfromMiddleforEvenorOdd(int[] array) {
        int rightIndex = array.length;
        int leftIndex = 0;

        if (array.length % 2 == 0) {
            rightIndex = array.length / 2;
            leftIndex = rightIndex - 1;
        } else {
            rightIndex = array.length / 2;
            leftIndex = rightIndex;
        }

        while (leftIndex >= 0 && rightIndex < array.length) {
            System.out.println("Left :" + array[leftIndex]);

            if (leftIndex != rightIndex) {
                System.out.print("Right :" + array[rightIndex]);
            }
            System.out.println();
            leftIndex--;
            rightIndex++;
        }

    }
}
