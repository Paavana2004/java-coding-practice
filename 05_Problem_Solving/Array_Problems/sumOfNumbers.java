public class sumOfNumbers {
    public static void main(String[] args) {
        int array[] = { 10, 3, 20, 7, 30 };
        int result = sumOfNumbers(array);
        System.out.println(result);
    }

    static int sumOfNumbers(int array[]) {
        int sum = 0;
        for (int i = 0; i < array.length; i = i + 2) {
            sum += array[i];
        }
        return sum;
    }
}
