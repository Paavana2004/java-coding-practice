public class manytimes {
    public static void main(String[] args) {
        int a[] = { 2, 5, 6, 2, 4, 8, 2, 6, 2, 8 };
        manytimes m = new manytimes();
        m.getCountRepeated(a, 0);
    }

    // static
    void getCountRepeated(int a[], int count) {
        for (int x : a) {
            if (x == 2) {
                count++;
            }
        }
        System.out.println("Count of Repeated numbers :" + count);
    }
}
