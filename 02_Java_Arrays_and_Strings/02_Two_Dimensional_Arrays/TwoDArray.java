import java.util.Arrays;

public class TwoDArray {
    public static void main(String[] args) {
        int array[][] = { { 3, 5, 9, 10 }, { 7, 6, 3, 12 }, { 4, 8, 1, 15 } };
        int array1[][] = { { 1, 0, 0 }, { 0, 1, 0 }, { 0, 0, 1 } };

        /*
         * int result = getSumOfTwoDarray(array);
         * System.out.println("The Sum Of matrix is: " + result);
         * 
         * int maxValue = findTheMaximum(array);
         * System.out.println("The maximum value is: " + maxValue);
         * 
         * int minValue = findTheMinimum(array);
         * System.out.println("The Minimum Value is: " + minValue);
         * 
         * int[] evenAndOdd = getCountOfEvenAndOdd(array);
         * System.out.println("The Count Of Even and Odd : " +
         * Arrays.toString(evenAndOdd));
         * 
         * boolean found = isElementFound(array, 8);
         * System.out.println("Is Value Found ? --> " + found);
         * 
         * int result1[][] = scalarMultiPlication(array, 2);
         * System.out.println("The Scalar Matrix :");
         * printElements(result1);
         * 
         * int sumOfmainDaigonal = sumOfMainDaigonal(array);
         * System.out.println("The Sum Of Main Daigonal :" + sumOfmainDaigonal);
         * 
         * int sumOfsecondaryDaigonal = sumOfSecondaryDaigonal(array);
         * System.out.println("The sum Of Secondary Daigonal :" +
         * sumOfsecondaryDaigonal);
         * 
         * int sumofEven = sumOfEven(array);
         * System.out.println("The sum of Even numbers :" + sumofEven);
         * 
         * int[] sumOfEachRow = getSumOfEachRow(array);
         * System.out.println("The sum Of Each Row : " + Arrays.toString(sumOfEachRow));
         * 
         * int[] sumOfeachColumn = getSumOfEachColumn(array);
         * System.out.println("The sum Of Column : " +
         * Arrays.toString(sumOfeachColumn));
         * 
         * int sumOfElements = getSumOfElementsGreaterThan50(array1);
         * System.out.println("The Sum Of Elements Greater Than 50 :" + sumOfElements);
         * 
         * int[] maxofEachrow = getMaximumOfEachRow(array);
         * System.out.println("The Maximum of Each Row :" +
         * Arrays.toString(maxofEachrow));
         * 
         * int minOfEven = getMinimumEven(array);
         * System.out.println("The minimum value of even :" + minOfEven);
         * 
         * int[][] multiply = multiplyEachElementbyNegative1(array, -1);
         * System.out.println("The matrix is Multiplied By -1 :");
         * printElements(multiply);
         */
        /*
         * int[][] multiplyMainDiagonalwith10 = multiplyMainDiagonalwith10(array);
         * System.out.println("The Main Diagonal is Multiplied by 10 :");
         * printElements(multiplyMainDiagonalwith10);
         */

        /*
         * int countOfRepeated = getCountOfrepeatedElements(array, 3);
         * System.out.println("The Count Of Repeated Element : " + countOfRepeated);
         * 
         * boolean isFound = isElementFoundInMainDiagonal(array, 1);
         * System.out.println("Is Element Found? --> " + isFound);
         */
        /*
         * int resultarray[][] = matrixMultiplication(array, array1);
         * printElements(resultarray);
         */

        printBoundary(array);

    }

    static int getSumOfTwoDarray(int[][] array) {
        int sum = 0;
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                sum = sum + array[row][col];
            }
        }
        return sum;
    }

    static int findTheMaximum(int[][] array) {
        int max = array[0][0];
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                if (array[row][col] > max) {
                    max = array[row][col];
                }
            }
        }
        return max;
    }

    static int findTheMinimum(int[][] array) {
        int min = array[0][0];
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                if (array[row][col] < min) {
                    min = array[row][col];
                }
            }
        }
        return min;
    }

    static int[] getCountOfEvenAndOdd(int[][] array) {
        int countOfEven = 0;
        int countOfOdd = 0;
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                if (array[row][col] % 2 == 0) {
                    countOfEven++;
                } else {
                    countOfOdd++;
                }
            }
        }
        return new int[] { countOfEven, countOfOdd };
    }

    static boolean isElementFound(int[][] array, int target) {
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                if (array[row][col] == target) {
                    return true;
                }
            }
        }
        return false;
    }

    static int[][] scalarMultiPlication(int[][] array, int scalar) {
        int[][] result = new int[3][3];
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                result[row][col] = array[row][col] * scalar;
            }
        }
        return result;
    }

    static int sumOfMainDaigonal(int[][] array) {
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

    static void printElements(int[][] array) {
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                System.out.print(array[row][col] + " ");
            }
            System.out.println();
        }
    }

    static int sumOfSecondaryDaigonal(int[][] array) {
        int sum = 0;
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                if ((row + col) == array[row].length - 1) {
                    sum = sum + array[row][col];
                }
            }
        }
        return sum;
    }

    static int sumOfEven(int[][] array) {
        int sum = 0;
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                if (array[row][col] % 2 == 0) {
                    sum = sum + array[row][col];
                }
            }
        }
        return sum;
    }

    static int[] getSumOfEachRow(int[][] array) {
        int result[] = new int[3];
        for (int row = 0; row < array.length; row++) {
            int sum = 0;
            for (int col = 0; col < array[row].length; col++) {
                sum = sum + array[row][col];
            }
            result[row] = sum;
        }
        return result;
    }

    static int[] getSumOfEachColumn(int[][] array) {
        int result[] = new int[3];
        for (int col = 0; col < array[0].length; col++) {
            int sum = 0;
            for (int row = 0; row < array.length; row++) {
                sum = sum + array[row][col];
            }
            result[col] = sum;
        }
        return result;
    }

    static int getSumOfElementsGreaterThan50(int[][] array1) {
        int sum = 0;
        for (int row = 0; row < array1.length; row++) {
            for (int col = 0; col < array1[row].length; col++) {
                if (array1[row][col] >= 50) {
                    sum = sum + array1[row][col];
                }
            }
        }
        return sum;
    }

    static int[] getMaximumOfEachRow(int[][] array) {
        int result[] = new int[3];
        for (int row = 0; row < array.length; row++) {
            int max = array[row][0];
            for (int col = 0; col < array[row].length; col++) {
                if (array[row][col] > max) {
                    max = array[row][col];
                }
                result[row] = max;
            }
        }
        return result;
    }

    static int getMinimumEven(int array[][]) {
        int minEven = 0;
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                if (array[row][col] % 2 == 0) {
                    minEven = array[row][col];
                }
                if (array[row][col] < minEven) {
                    minEven = array[row][col];
                }
            }
        }
        return minEven;
    }

    static int[][] multiplyEachElementbyNegative1(int[][] array, int value) {
        int result[][] = new int[3][3];
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                result[row][col] = array[row][col] * value;
            }
        }
        return result;
    }

    static int[][] multiplyMainDiagonalwith10(int[][] array) {
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                if (row == col) {
                    array[row][col] = array[row][col] * 10;
                }
            }
        }
        return array;
    }

    static int getCountOfrepeatedElements(int array[][], int value) {
        int count = 0;
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                if (array[row][col] == value) {
                    count++;
                }
            }
        }
        return count;
    }

    static boolean isElementFoundInMainDiagonal(int array[][], int key) {
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                if (row == col) {
                    if (array[row][col] == key) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    static int[][] transpose(int[][] array) {
        int result[][] = new int[array[0].length][array.length];
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                result[col][row] = array[row][col];

                System.out.print(result[col][row] + " ");
            }
            System.out.println();
        }
        return result;
    }

    static int diagonalSum(int[][] array) {
        int sum = 0;
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                if (row == col) {
                    sum = sum + array[row][col];
                }
                if (row + col == array[row].length - 1 && row != col) {
                    sum = sum + array[row][col];
                }
            }
        }
        return sum;
    }

    static int[][] matrixMultiplication(int[][] array, int[][] array1) {
        int[][] result = new int[array.length][array[0].length];
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[0].length; col++) {
                for (int k = 0; k < array1.length; k++) {
                    result[row][col] = result[row][col] + array[row][k] * array1[k][col];
                }
            }
        }
        return result;
    }

    static void printBoundary(int[][] array) {
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                if ((row > 0 && row < array.length - 1) && (col > 0 && col < array[row].length - 1)) {
                    System.out.print("  ");
                } else {
                    System.out.print(array[row][col] + " ");
                }

            }
            System.out.println();
        }
    }
}
