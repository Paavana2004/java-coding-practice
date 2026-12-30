public class SumofFirstandLast {
    public static void main(String[] args) {
        int array[] = { 23, 45 };
        int result = sumofFirstandLast(array);
        System.out.println(result);
    }

    static int sumofFirstandLast(int array[]) {
        int sum = 0;
        int right = array.length - 1;
        sum = array[0] + array[right];
        return sum;
    }
}
