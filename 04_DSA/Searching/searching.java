public class searching {
    public static void main(String[] args) {
        int a[] = { 10, 20, 40, 30, 70 };
        // System.out.println(isThereElement(a));
        searching s = new searching();
        s.isThereElement(a);
    }

    // static
    void isThereElement(int a[]) {
        int key = 30;s

        for (int x : a) {
            System.out.println(x);
            if (x == key) {
                // return true;
                break;
                // continue;
            }
        }
        // return false;
    }
}
