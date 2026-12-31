public class foreach {
    public static void main(String[] args) {
        traverseArray(new int[] { 1, 2, 3, 4 });

        /*
         * int arr[] = { 1, 2, 3, 4 };
         * traverseArray(arr);
         */
    }

    static void traverseArray(int[] arr) {
        for (int x : arr) {
            System.out.print(x);
        }
    }
}
