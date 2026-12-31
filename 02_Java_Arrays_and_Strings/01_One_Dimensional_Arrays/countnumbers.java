public class countnumbers {
    public static void main(String[] args) {
        int a[] = { -2, 5, 7, 0, -3, 0, 6, 1, -9 };
        countnumbers c = new countnumbers();
        c.getCountNumbers(a, 0, 0, 0);
    }

    // static
    void getCountNumbers(int a[], int positive, int negative, int zeroes) {

        for (int array : a) {
            if (array > 0) {
                positive++;
            } else if (array < 0) {
                negative++;

            } else {
                zeroes++;

            }
        }
        System.out.println("Positive Count :" + positive);
        System.out.println("Negative count :" + negative);
        System.out.println("Zeroes Count :" + zeroes);

    }
}
