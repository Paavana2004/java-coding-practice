public class varargs {
    public static void main(String[] args) {

        show();
        show(10);
        System.out.println();
        show(10, 20);
        show(15, 12, 45, 78, 39);
    }

    // static void show(int x , int...a)
    static void show(int... a) {
        System.out.println("Arguements");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i]);
            if (i != a.length - 1) {
                System.out.print(",");
            }
        }

    }

    /*
     * static void show() {
     * System.out.println("No Args");
     * }
     * 
     * static void show(int a) {
     * System.out.println("One Arg");
     * }
     * 
     * static void show(int a, int b) {
     * System.out.println("Two Args");
     * }
     */
}
