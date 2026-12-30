public class reference3 {
    public static void main(String[] args) {
        int[] a = { 10, 20, 30, 40 };

        change(a);
        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i]);
        }

    }

    static void change(int[] c) {
        c[1] = 200;
    }
}
