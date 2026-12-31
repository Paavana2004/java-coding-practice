public class functionarray {

    static void update(int b[]) {
        b[0] = 100;
        System.out.println("Inside update :" + b[0]);
    }

    public static void main(String[] args) {
        int a[] = { 10, 20, 30, 40 };
        System.out.println("Before Method Call :" + a[0]);
        update(a);

        System.out.println("After method call :" + a[0]);
    }
}
