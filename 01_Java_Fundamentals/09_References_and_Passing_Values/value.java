public class value {
    public static void main(String[] args) {
        int x = 10;
        change(x);
        System.out.println(x);
    }

    static void change(int a) {
        a = 20;
    }
}
