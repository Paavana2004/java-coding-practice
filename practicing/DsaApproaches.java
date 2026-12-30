public class DsaApproaches {
    public static void main(String[] args) {
        int array[] = { 1, 2, 3, 4, 5 };

        leftToRightApproach(array);
        System.out.println();

        rightToLeftApproach(array);
        System.out.println();

        twoPointersfromLeftandRightforEVEN(array);
        System.out.println();

        twoPointersfromLeftandRightforODD(array);
        System.out.println();

        twoPointersfromLeftandRightforBothEVENandODD(array);
        System.out.println();

        twoPointersfromMiddleforEVENandODD(array);
    }

    static void leftToRightApproach(int array[]) {
        System.out.println("Left to Right Approach :");
        for (int index : array) {
            System.out.print(index);

            if (index <= array.length - 1) {
                System.out.print(" --> ");
            }
        }

    }

    static void rightToLeftApproach(int[] array) {
        System.out.println("Right to Left Approach :");
        for (int i = array.length - 1; i >= 0; i--) {
            System.out.print(array[i]);
            if (i > 0) {
                System.out.print(" --> ");
            }
        }
    }

    static void twoPointersfromLeftandRightforEVEN(int[] array) {
        System.out.println("Two Pointers from Left and Right that is for Even : ");
        int leftIndex = 0;
        int rightIndex = array.length - 1;

        while (rightIndex > leftIndex) {
            System.out.println("Left :" + array[leftIndex] + " Right :" + array[rightIndex]);
            rightIndex--;
            leftIndex++;
        }
    }

    static void twoPointersfromLeftandRightforODD(int[] array) {
        System.out.println("Two Pointers from Left and Right that is for Odd : ");
        int leftIndex = 0;
        int rightIndex = array.length - 1;

        while (rightIndex >= leftIndex) {
            System.out.println("Left : " + array[leftIndex]);
            if (rightIndex != leftIndex) {
                System.out.println("Right :" + array[rightIndex]);
            }
            leftIndex++;
            rightIndex--;
        }

    }

    static void twoPointersfromLeftandRightforBothEVENandODD(int array[]) {
        System.out.println("Two Pointers from Left and Right for Both EVEN and ODD :");
        int leftIndex = 0;
        int rightIndex = array.length - 1;

        while (rightIndex >= leftIndex) {
            System.out.println("Left :" + array[leftIndex]);
            if (rightIndex != leftIndex) {
                System.out.println("Right :" + array[rightIndex]);
            }
            leftIndex++;
            rightIndex--;
        }
    }

    static void twoPointersfromMiddleforEVENandODD(int[] array) {
        int rightIndex;
        int leftIndex;
        if (array.length % 2 == 0) {
            rightIndex = array.length / 2;
            leftIndex = rightIndex - 1;
        } else {
            rightIndex = array.length / 2;
            leftIndex = rightIndex;
        }

        while (rightIndex <= array.length && leftIndex >= 0) {
            System.out.println("Left :" + array[leftIndex]);
            if (rightIndex != leftIndex) {
                System.out.println("Right :" + array[rightIndex]);
            }
            leftIndex--;
            rightIndex++;
        }
    }
}
