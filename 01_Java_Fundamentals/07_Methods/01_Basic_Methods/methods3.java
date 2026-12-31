public class methods3 {
    // DEMO OF INSTANCE METHOD CREATE OBJECT AND ACCESS
    int max(int x, int y) {
        if (x > y)
            return x;
        else
            return y;
    }

    public static void main(String[] args) {
        int a = 10, b = 15;
        methods3 i = new methods3();
        int j = i.max(a, b);
        System.out.println(j);
    }
}
