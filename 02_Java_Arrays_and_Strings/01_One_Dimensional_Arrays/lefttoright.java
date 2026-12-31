public class lefttoright {
    public static void main(String[] args) {
        int array[] = { 1, 2, 3, 4, 5, 6 };
        lefttorightApproach(array);
        System.out.println();

        righttoleftApproach(array);
        System.out.println();

        twoPointersApproachforEven(array);
        System.out.println();

        /*
         * twoPointersApproachforODD(array);
         * System.out.println();
         */

        twoPointerApproachfromMiddle(array);
    }

    static void lefttorightApproach(int array[]) {
        System.out.println("Print Elements from Left to Right :");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i != array.length - 1) {
                System.out.print(" -> ");
            }
        }
    }

    static void righttoleftApproach(int array[]) {
        System.out.println("Print Elements from Right to Left :");
        for (int i = array.length - 1; i >= 0; i--) {
            System.out.print(array[i]);
            if (i > 0) {
                System.out.print(" -> ");
            }
        }
    }

    static void twoPointersApproachforEven(int array[]) {
        System.out.println("Two Pointers Approach from Left and Right :");
        int leftIndex = 0;
        int rightIndex = array.length - 1;
        while (leftIndex <= rightIndex) {
            System.out.println("Left :" + array[leftIndex]);

            if (leftIndex != rightIndex) {
                System.out.println("Right :" + array[rightIndex]);
            }

            rightIndex--;
            leftIndex++;
        }
    }

    static void twoPointersApproachforODD(int array[]) {
        System.out.println("Two Pointers Approach from Left and Right :");
        int leftIndex = 0;
        int rightIndex = array.length - 1;
        while (leftIndex <= rightIndex) {
            System.out.println("Left :" + array[leftIndex]);

            if (leftIndex != rightIndex) {
                System.out.println("Right :" + array[rightIndex]);
            }

            leftIndex++;
            rightIndex--;
        }
    }

    static void twoPointerApproachfromMiddle(int[] array) {
        int leftIndex = 0;
        int rightIndex = 0;
        if (array.length % 2 == 0) {
            rightIndex = array.length / 2;
            leftIndex = rightIndex - 1;
        } else {
            rightIndex = array.length / 2;
            leftIndex = rightIndex;
        }

        while (leftIndex >= 0 && rightIndex < array.length) {
            System.out.println("Left :" + array[leftIndex]);
            if (leftIndex < rightIndex) {
                System.out.println("Right :" + array[rightIndex]);
            }
            leftIndex--;
            rightIndex++;
        }
    }

}
