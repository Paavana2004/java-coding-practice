import java.util.*;

public class TwoDArray08 {
    public static void main(String[] args) {
        int array[][] = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        int array1[][] = { { 10, 20, 30, 40 }, { 20, 50, 60, 10 }, { 70, 80, 30, 90 } };
        /*
         * printElements(array);
         * 
         * printRowByRow(array, 3);
         * 
         * printColumnByColumn(array, 1);
         */

        printElementsAccordingtoRowandCol(array, 2, 2);

        System.out.println();

        /*
         * printLastElement(array);
         * 
         * int count = getCountOfElements(array);
         * System.out.println(count);
         */
        int value = getsecondLargest(array);
        System.out.println(value);

        int[] result = getSumofEachRow(array);
        System.out.println(Arrays.toString(result));

        int max = getMaxSumofEachRow(array);
        System.out.println(max);

        int largest[] = getLargestOfEachRow(array);
        System.out.println(Arrays.toString(largest));

        int smallest[] = getsmallestOfEachRow(array);
        System.out.println(Arrays.toString(smallest));

        int sum[] = getSumOfEachColumn(array);
        System.out.println(Arrays.toString(sum));

        int largestOfCloumn[] = getLargestOfEachColumn(array);
        System.out.println(Arrays.toString(largestOfCloumn));

        int smallestOfEachColumn[] = getSmallestOfEachColumn(array);
        System.out.println(Arrays.toString(smallestOfEachColumn));

        int[][] transpose = transposeMatrix(array);
        printElements(transpose);

        int sumOfMaindiagonal = getSumOfmainDiagonal(array);
        System.out.println("The sum Of Main diagonal :" + sumOfMaindiagonal);

        int sumOfSecondaryDiagonal = getsumOfSecondaryDiagonal(array);
        System.out.println("the sum Of Secondary diagonal ;" + sumOfSecondaryDiagonal);

        boolean sumOfRowsAreSame = checkEcahRowHasSameSum(array);
        System.out.println(sumOfRowsAreSame);

        int[][] sumOfTwoMatrix = getSumOfTwoMatrices(array, array1);
        printElements(sumOfTwoMatrix);

        System.out.println();

        int[][] subtractionOfTwomatrix = subtractionOfTwoMatrices(array, array1);
        printElements(subtractionOfTwomatrix);

        int difference = getDifferenceofMainAndSecondary(array);
        System.out.println(difference);

        /*
         * int[][] multiplication = multiplicationOfTwoMatrix(array, array1);
         * printElements(multiplication);
         */

        boolean identityMatrix = checkIdentityMatrix(array);
        System.out.println(identityMatrix);

        boolean symmetric = checkSymmetricMatrix(array);
        System.out.println(symmetric);

        int wealth = findMaximumWealth(array);
        System.out.println(wealth);

        /*
         * int luckyNumber = getLuckyNumber(array);
         * System.out.println(luckyNumber);
         */

        int[][] image = flipAndInvertImage(array);
        printElements(image);

        int array2[] = { 1, 2, 3 };
        int resultarray[] = reverseInteger(array2);
        System.out.println(Arrays.toString(resultarray));

        int[][] upperTriangle = printUpperTriangle(array1);
        printElements(upperTriangle);

        int[][] lowerTriangle = printLowerTriangle(array1);
        printElements(lowerTriangle);

        /*
         * int[][] reverseColumn = reverseEachColumn(array1);
         * printElements(reverseColumn);
         */

        /*
         * int[][] zeroToOne = convertzerotoOne(array);
         * printElements(zeroToOne);
         */

        getDuplicateElements(array1);

        int[][] rotatematrix = rotateMatrix90Degrees(array);
        printElements(rotatematrix);
    }

    static void printElements(int[][] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }

    static void printRowByRow(int[][] array, int rowNumber) {
        if (rowNumber > array.length - 1 || rowNumber < 0) {
            System.out.println("Invalid row.");
            return;
        }
        for (int col = 0; col < array[rowNumber - 1].length; col++) {

            System.out.print(array[rowNumber - 1][col] + " ");
        }
    }

    static void printColumnByColumn(int[][] array, int colNumber) {
        if (colNumber > array[0].length - 1 || colNumber < 0) {
            System.out.println("Invalid column.");
            return;
        }
        for (int row = 0; row < array.length; row++) {
            System.out.print(array[row][colNumber - 1] + " ");
        }
    }

    static void printElementsAccordingtoRowandCol(int[][] array, int rowNumber, int colNumber) {

        for (int col = 0; col < array[rowNumber - 1].length; col++) {
            System.out.print(array[rowNumber - 1][col] + " ");

        }
        System.out.println();
        for (int row = 0; row < array.length; row++) {
            System.out.println(array[row][colNumber - 1] + " ");
        }

    }

    static void printLastElement(int array[][]) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (i == array.length - 1 && j == array[i].length - 1) {
                    System.out.println(array[i][j]);
                }
            }
        }
    }

    static int getCountOfElements(int[][] array) {
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                count++;
            }
        }
        return count;
    }

    static int getsecondLargest(int[][] array) {
        int largest = array[0][0];
        int secondLargest = array[0][0];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (array[i][j] > largest) {
                    secondLargest = largest;
                    largest = array[i][j];
                }
            }
        }
        return secondLargest;
    }

    static int[] getSumofEachRow(int array[][]) {
        int result[] = new int[array.length];
        for (int row = 0; row < array.length; row++) {
            int sum = 0;
            for (int col = 0; col < array[0].length; col++) {
                sum = sum + array[row][col];
            }
            result[row] = sum;
        }
        return result;
    }

    static int getMaxSumofEachRow(int array[][]) {
        int result[] = new int[array.length];
        int maxIndex = 0;
        for (int row = 0; row < array.length; row++) {
            int sum = 0;
            for (int col = 0; col < array[0].length; col++) {
                sum = sum + array[row][col];
            }
            result[row] = sum;
            if (result[row] > result[maxIndex]) {
                maxIndex = row;
            }
        }
        return maxIndex + 1;
    }

    static int[] getLargestOfEachRow(int array[][]) {
        int result[] = new int[array.length];
        for (int row = 0; row < array.length; row++) {
            int largest = array[row][0];
            for (int col = 0; col < array[row].length; col++) {
                if (largest < array[row][col]) {
                    largest = array[row][col];
                }
            }
            result[row] = largest;
        }
        return result;
    }

    static int[] getsmallestOfEachRow(int array[][]) {
        int result[] = new int[array.length];
        for (int row = 0; row < array.length; row++) {
            int smallest = array[row][0];
            for (int col = 0; col < array[row].length; col++) {
                if (smallest > array[row][col]) {
                    smallest = array[row][col];
                }
            }
            result[row] = smallest;
        }
        return result;
    }

    static int[] getSumOfEachColumn(int[][] array) {
        int result[] = new int[array[0].length];
        for (int i = 0; i < array[0].length; i++) {
            int sum = 0;
            for (int j = 0; j < array.length; j++) {
                sum = sum + array[j][i];
            }
            result[i] = sum;
        }
        return result;
    }

    static int[] getLargestOfEachColumn(int[][] array) {
        int result[] = new int[array[0].length];
        for (int col = 0; col < array[0].length; col++) {
            int largest = array[0][col];
            for (int row = 0; row < array.length; row++) {
                if (array[row][col] > largest) {
                    largest = array[row][col];
                }
            }
            result[col] = largest;
        }
        return result;
    }

    static int[] getSmallestOfEachColumn(int[][] array) {
        int result[] = new int[array[0].length];
        for (int col = 0; col < array[0].length; col++) {
            int smallest = array[col][0];
            for (int row = 0; row < array.length; row++) {
                if (array[col][row] < smallest) {
                    smallest = array[col][row];
                }
            }
            result[col] = smallest;
        }
        return result;
    }

    static int[][] transposeMatrix(int[][] array) {
        int[][] result = new int[array.length][array[0].length];
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                result[row][col] = array[col][row];
            }
            System.out.println();
        }
        return result;
    }

    static int getSumOfmainDiagonal(int[][] array) {
        int sum = 0;
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                if (row == col) {
                    sum = sum + array[row][col];
                }
            }
        }
        return sum;
    }

    static int getsumOfSecondaryDiagonal(int[][] array) {
        int sum = 0;
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                if (row + col == array[row].length - 1) {
                    sum = sum + array[row][col];
                }
            }
        }
        return sum;
    }

    static boolean checkEcahRowHasSameSum(int[][] array) {
        int previousSum = 0;
        for (int i = 0; i < array.length; i++) {
            int sum = 0;
            for (int j = 0; j < array[i].length; j++) {
                sum = sum + array[i][j];
            }
            if (i == 0) {
                previousSum = sum;
            }
            if (previousSum != sum) {
                return false;
            }
        }
        return true;
    }

    static int[][] getSumOfTwoMatrices(int[][] array, int[][] array1) {
        int[][] C = new int[array.length][array[0].length];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                C[i][j] = array[i][j] + array1[i][j];
            }
        }
        return C;
    }

    static int[][] subtractionOfTwoMatrices(int[][] array, int[][] array1) {
        int[][] C = new int[array.length][array[0].length];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                C[i][j] = array[i][j] - array1[i][j];
            }
        }
        return C;
    }

    static int getDifferenceofMainAndSecondary(int[][] array) {
        int mainSum = 0;
        int secondarySum = 0;
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (i == j) {
                    mainSum = mainSum + array[i][j];
                }
                if (i + j == (array[i].length - 1)) {
                    secondarySum = secondarySum + array[i][j];
                }
            }
        }
        int difference = Math.abs(mainSum - secondarySum);
        return difference;
    }

    static int[][] multiplicationOfTwoMatrix(int[][] array, int[][] array1) {
        int[][] result = new int[array.length][array1.length];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array1[i].length; j++) {
                for (int k = 0; k < array.length; k++) {
                    result[i][j] = result[i][j] + array[i][k] * array1[k][j];
                }
            }
        }
        return result;
    }

    static boolean checkIdentityMatrix(int[][] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (i == j && array[i][j] != 1) {
                    return false;
                }
                if (i != j && array[i][j] != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    static boolean checkSymmetricMatrix(int[][] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (array[i][j] != array[j][i]) {
                    return false;
                }
            }
        }
        return true;
    }

    static int findMaximumWealth(int array[][]) {
        int maximumWealth = 0;
        for (int i = 0; i < array.length; i++) {
            int sum = 0;
            for (int j = 0; j < array[i].length; j++) {
                sum = sum + array[i][j];
            }
            if (i == 0) {
                maximumWealth = sum;
            }
            if (maximumWealth < sum) {
                maximumWealth = sum;
            }
        }
        return maximumWealth;
    }

    static int getLuckyNumber(int[][] array) {
        for (int row = 0; row < array.length; row++) {
            int min = array[row][0];
            for (int col = 0; col < array[row].length; col++) {
                if (min > array[row][col]) {
                    min = array[row][col];
                }
                return min;
            }
        }

        return -1;
    }

    static int[][] flipAndInvertImage(int[][] image) {
        int[][] result = new int[image.length][image[0].length];

        for (int row = 0; row < image.length; row++) {

            for (int col = image[row].length - 1; col >= 0; col--) {
                result[row][image.length - col - 1] = 1 - image[row][col];
            }
        }
        return result;
    }

    static int[] reverseInteger(int[] array) {
        int result[] = new int[array.length];
        int index = 0;
        for (int i = array.length - 1; i >= 0; i--) {
            result[index] = array[i];
            index++;
        }
        return result;
    }

    static int[][] printUpperTriangle(int[][] array) {
        int result[][] = new int[array.length][array[0].length];
        for (int i = 0; i < array.length; i++) {
            for (int j = i; j < array[i].length; j++) {
                result[i][j] = array[i][j];
            }

        }
        return result;
    }

    static int[][] printLowerTriangle(int[][] array) {
        int result[][] = new int[array.length][array[0].length];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (j <= i) {
                    result[i][j] = array[i][j];
                }
            }
        }
        return result;
    }

    static int[][] reverseEachColumn(int[][] array) {
        int[][] result = new int[array.length][array[0].length];
        for (int row = array[0].length - 1; row >= 0; row--) {
            for (int col = 0; col < array.length; col++) {
                result[array.length - row - 1][col] = array[row][col];
            }
        }
        return result;
    }

    static int[][] convertzerotoOne(int[][] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[0].length; j++) {

                array[i][j] = 1 - array[i][j];
            }
        }
        return array;
    }

    static void getDuplicateElements(int[][] array) {
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                for (int i = 0; i < array.length; i++) {
                    for (int j = 0; j < array[i].length; j++) {
                        if (row == i && col == j) {
                            continue;
                        }
                        if (array[row][col] == array[i][j]) {

                            System.out.println(array[i][j]);
                        }
                    }
                }
            }
        }
    }

    static int[][] rotateMatrix90Degrees(int[][] array) {
        int[][] result = new int[array[0].length][array.length];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                result[j][array.length - 1 - i] = array[i][j];

            }
        }
        return result;
    }
}