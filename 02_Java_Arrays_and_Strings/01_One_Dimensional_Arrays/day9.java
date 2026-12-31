import java.util.Arrays;

public class day9 {
    public static void main(String[] args) {
        // int arr[5]; wrong because array expect maaduthe compiler
        int arr1[] = new int[5];
        System.out.println(arr1);// Hash value
        System.out.println(Arrays.toString(arr1));// default value 00000

        int arr2[] = { 10, 20, 30 };
        System.out.println(arr2);// Hash value
        System.out.println(Arrays.toString(arr2));
    }
}
