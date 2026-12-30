public class Swapelements {
    public static void main(String[] args) {
        int array[] = { 10, 20, 30, 40, 50 };
        swapElements(array);
    }

    static void swapElements(int array[]) {
        if (array == null || array.length == 0) {
            return;
        }
        int leftIndex = 0;
        int rightIndex = array.length - 1;
        while (leftIndex != rightIndex) {
            int temp = array[leftIndex];
            array[leftIndex] = array[rightIndex];
            array[rightIndex] = temp;
            leftIndex++;
            rightIndex--;
        }
    }
}
