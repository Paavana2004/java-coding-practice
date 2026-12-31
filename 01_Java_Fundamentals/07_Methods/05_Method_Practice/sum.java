public class sum {

    static int getsumofTwo(int arr[]) {
        int sum = 0;
        for (int x : arr) {
            // sum += x;
            sum = sum + x;
        }
        return sum;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4 };
        // int result = getsumofTwo(arr);
        System.out.println(getsumofTwo(arr));
    }
}
