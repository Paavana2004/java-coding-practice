import java.util.Arrays;

public class evenorOdd3 {
    public static void main(String[] args) {
        int array[] = { 4, 7, 10, 3 };
        int[] result = eveneorodd(array);
        System.out.println(Arrays.toString(array));
    }

    static int[] eveneorodd(int array[]) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 0) {
                array[i] = array[i] / 2;
            } else {
                array[i] = array[i] * 2;
            }
        }
        return array;
    }
}
