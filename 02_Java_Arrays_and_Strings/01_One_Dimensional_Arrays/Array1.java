public class Array1 {
    public static void main(String[] args) {
        int a[] = new int[5];
        // { 1, 2, 3, 4, 5 };
        // a[2] = 6;
        /*
         * System.out.println(a[0]);
         * System.out.println(a[1]);
         * System.out.println(a[2]);
         * System.out.println(a[3]);
         * System.out.println(a[4]);
         */
        //System.out.println(a);
         arrayElements(a);
    }

    static void arrayElements(int a[]) {

        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i]);
        }
    }
}
