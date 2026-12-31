public class Averageofarray {
    public static void main(String[] args) {
        int arr[] = { 20, 30, 10, 40 };
        Averageofarray a = new Averageofarray();
        int average = a.getAverage(arr);
        System.out.println("The Average :" + average);
    }

    // static
    int getSum(int arr[]) {
        int sum = 0;
        for (int value : arr) {
            sum += value;
        }
        return sum;
    }

    int getAverage(int arr[]) {
        return getSum(arr) / arr.length;
    }
}
