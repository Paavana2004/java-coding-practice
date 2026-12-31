public class add {
    public static void main(String[] args) {
        int value1 = 482;
        int value2 = value1 % 10;
        int value3 = value1 / 10;
        int value4 = value3 % 10;
        int value5 = value3 / 10;
        int value6 = value5 % 10;

        int sum = value2 + value4 + value6;
        System.out.println("Sum of the Digits : " + sum);
    }
}
