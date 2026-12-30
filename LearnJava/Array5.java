import java.util.Scanner;

public class Array5 {
    public static void main(String[] args) {
        /*
         * int array[] = { 40, 20 };
         * int number = 30;
         */

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of an Array :");
        int n = sc.nextInt();

        System.out.println("Enter the array :");
        int array[] = new int[n];
        for (int i = 0; i < array.length; i++) {
            array[i] = sc.nextInt();
        }

        System.out.println("Enter the Number :");
        int number = sc.nextInt();

        searchElement(array, number);

    }

    static void searchElement(int array[], int number) {
        if (array == null || array.length == 0) {
            System.out.println("Array is empty");
            return;
        }
        for (int index = 0; index < array.length; index++) {

            if (number > array[index]) {
                System.out.println(number + " > " + array[index]);
            } else if (number == array[index]) {
                System.out.println(number + " == " + array[index]);
            } else if (number < array[index]) {
                System.out.println(number + " < " + array[index]);
            }
        }

    }
}
