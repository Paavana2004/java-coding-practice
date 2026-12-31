public class BinarySearch2 {
    public static void main(String[] args) {
        int array[] = { 10, 20, 30, 40, 50 };
        int result = binarySearch(array, 40);
        System.out.println(result);

    }

    static int binarySearch(int array[], int target) {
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
}
