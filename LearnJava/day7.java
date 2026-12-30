public class day7 {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        // b = a;
        int c = a;
        a = b;
        b = c;

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }
}
