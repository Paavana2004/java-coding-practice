public class extract {
    public static void main(String[] args) {
        int value1 = 786;
        int value2 = value1 % 10;
        int value3 = value1 / 10;
        int value4 = value3 % 10;
        int value5 = value3 / 10;

        System.out.println(value2);
        System.out.println(value4);
        System.out.println(value5);
    }
}
