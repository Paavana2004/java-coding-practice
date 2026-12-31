public class Average {
    public static void main(String[] args) {
        int array[] = { 10, 20, 30, 40, 50 };
        double result = calculateAverage(array);
        System.out.println(result);
    }

    static double calculateAverage(int array[]) {
        if (array == null || array.length == 0) {
            return -1;
        }
        double sum = 0;
        double average = 0;
        for (int i = 0; i < array.length; i++) {
            sum += array[i];
        }
        average = sum / array.length;
        return average;
    }
}
