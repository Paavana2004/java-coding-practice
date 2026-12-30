public class SecondLargest1 {
    public static void main(String[] args) {
        int array[] = { 88, 5, 25, 60, 130, 77 };
        int secondLargest = findSecondLargest(array);
        System.out.println(secondLargest);

        // findDuplicates();

        findUniqueElements();

        frequencyOfEveryElement();

        maximumFrequency();

        minimumFrequency();

        commonElementsBetweenTwoArrays();

        boolean result = checkArrayContainsDuplicates();
        System.out.println(result);

        int value = findMissingNumber();
        System.out.println(value);
    }

    static int findSecondLargest(int array[]) {
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        for (int i = 0; i < array.length; i++) {

            if (array[i] > max) {
                secondMax = max;
                max = array[i];
            } else if (secondMax < array[i] && array[i] < max) {
                secondMax = array[i];
            }
        }
        return secondMax;
    }

    static void findDuplicates() {
        int array[] = { 10, 20, 30, 20, 40, 10, 50 };
        for (int i = 0; i < array.length; i++) {
            boolean isFound = false;
            for (int k = i - 1; k >= 0; k--) {
                if (array[k] == array[i]) {
                    isFound = true;
                    break;
                }
            }
            if (isFound) {
                continue;
            }
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] == array[j]) {
                    System.out.println(array[i]);
                    break;
                }
            }
        }
    }

    static void findUniqueElements() {
        int array[] = { 10, 20, 30, 20, 40, 10, 50 };
        for (int i = 0; i < array.length; i++) {
            boolean isFound = false;
            for (int k = i - 1; k >= 0; k--) {
                if (array[k] == array[i]) {
                    isFound = true;
                    break;
                }
            }
            if (isFound) {
                continue;
            }
            boolean found = false;
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] == array[j]) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println(array[i]);
            }
        }

    }

    static void frequencyOfEveryElement() {

        int[] array = { 10, 20, 10, 30, 20, 10, 40 };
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
            int count = 0;
            for (int j = i; j < array.length; j++) {
                if (array[i] == array[j]) {
                    count++;
                }
            }
            System.out.println(array[i] + "-->" + count);
        }
    }

    static void maximumFrequency() {
        int[] array = { 10, 20, 10, 30, 20, 10, 40 };
        int maxElement = 0;
        int maxcount = 0;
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
            int count = 0;
            for (int j = i; j < array.length; j++) {
                if (array[i] == array[j]) {
                    count++;
                }
            }
            System.out.println(array[i] + "-->" + count);
            if (maxcount < count) {
                maxcount = count;
                maxElement = array[i];
            }
        }
        System.out.println("The maximum frequency of an element is :" + maxElement);
    }

    static void minimumFrequency() {
        int array[] = { 10, 20, 10, 30, 20, 10, 40 };
        int minElement = 0;
        int minCount = Integer.MAX_VALUE;
        for (int i = 0; i < array.length; i++) {
            boolean isFound = false;
            for (int k = i - 1; k >= 0; k--) {
                if (array[k] == array[i]) {
                    isFound = true;
                    break;
                }
            }
            if (isFound) {
                continue;
            }
            int count = 0;
            for (int j = i; j < array.length; j++) {
                if (array[i] == array[j]) {
                    count++;
                }
            }

            if (minCount >= count) {
                minCount = count;
                minElement = array[i];
            }
        }
        System.out.println(minElement);
    }

    static void commonElementsBetweenTwoArrays() {
        int[] array1 = { 10, 20, 30, 40, 50 };
        int[] array2 = { 30, 40, 60, 70, 80 };
        for (int i = 0; i < array1.length; i++) {
            for (int j = 0; j < array2.length; j++) {
                if (array1[i] == array2[j]) {
                    System.out.println(array1[i]);
                    break;
                } else {
                    continue;
                }
            }
        }
    }

    static boolean checkArrayContainsDuplicates() {
        int[] array = { 10, 20, 30, 40, 20, 50 };
        boolean isFound = false;
        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] == array[j]) {
                    isFound = true;
                    break;
                } else {
                    continue;
                }
            }
        }
        return isFound;
    }

    static int findMissingNumber() {
        int[] array = { 1, 2, 4, 5, 6 };
        int n = 6;
        int sum = 0;
        int actualSum = 0;
        int difference = 0;
        for (int i = 0; i <= n; i++) {
            actualSum = actualSum + i;
        }
        for (int j = 0; j < array.length; j++) {
            sum = sum + array[j];
        }
        difference = actualSum - sum;
        return difference;
    }
}