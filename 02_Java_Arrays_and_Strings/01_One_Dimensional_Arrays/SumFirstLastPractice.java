public class SumFirstLastPractice {
    public static void main(String[] args) {
        int array[] = { 7, 3, 9, 4 };
        int result = calculateSumofFirstandLast(array);
        System.out.println(result);
    }

    static int calculateSumofFirstandLast(int array[]) {
        int sum = 0;
        int first = array[0];
        int last = array[array.length - 1];
        sum = first + last;
        return sum;
    }
}

