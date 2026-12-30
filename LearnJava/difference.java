public class difference {
    public static void main(String[] args) {
        int array[] = { 14, 3, 27, 9 };
        int result = differenceBetweenMaxAndMin(array);
        System.out.println(result);
    }

    static int differenceBetweenMaxAndMin(int array[]) {
        if (array == null || array.length == 0) {
            return -1;
        }
        int max = array[0];
        int min = array[0];
        int difference = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            } else if (array[i] < min) {
                min = array[i];
            }
        }
        difference = max - min;
        return difference;
    }
}
