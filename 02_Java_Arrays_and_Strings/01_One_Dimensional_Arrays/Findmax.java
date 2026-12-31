public class Findmax {
    public static void main(String[] args) {
        int[] a = { 23, 45, 6, 9 };
        System.out.println(findMax(a));
    }

    static int findMax(int a[]) {
        int max = a[0];// yake a[0] andre array alli iro first number na maximum antha consider
                       // maadbeku

        for (int value : a) {
            if (max < value) {
                max = value;
            }
        }
        return max;
    }

}
