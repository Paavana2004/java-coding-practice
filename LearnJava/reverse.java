public class reverse {
    public static void main(String[] args) {
        int value1 = 5274;
        int value2 = value1 % 10;
        int value3 = value1 / 10;
        int value4 = value3 % 10;
        int value5 = value3 / 10;
        int value6 = value5 % 10;
        int value7 = value5 / 10;

        System.out.println();
        System.out.println("The given number to reverse is : " + value1);
        System.out.println();
        // System.out.println(value2 + "" + value4 + "" +value6);\
        int first_digit = value2 * 1000;
        int second_digit = value4 * 100;
        int third_digit = value6 * 10;
        int fourth_digit = value7 * 1;
        int reversed_value = first_digit + second_digit + third_digit + fourth_digit;
        System.out.println("After reversing the number : " + reversed_value);
        System.out.println();
    }
}
