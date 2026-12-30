public class divisibleby3 {
    public static void main(String[] args) {
        int a[] = { 3, 5, 6, 8, 9, 10, 11, 12, 15 };
        divisibleby3 d = new divisibleby3();
        d.displayDivisibleby3(a);
    }

    // static
    void displayDivisibleby3(int a[]) {
        for (int x : a) {
            if (x % 3 == 0) {
                System.out.print(x + " ");
            }
        }
    }
}
