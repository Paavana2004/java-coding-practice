import java.util.Arrays;

public class MoveZeroes {
    public static void main(String[] args) {
        int array[] = { 12, 0, 1, 3, 0, 4, 0 };
        int result[] = moveZeroestoLeft(array);
        System.out.println(Arrays.toString(result));
    }

    static int[] moveZeroestoLeft(int array[]) {
        int readIndex = array.length - 1;
        int writeIndex = readIndex;
        while (readIndex >= 0) {
            if (array[readIndex] != 0) {
                array[writeIndex] = array[readIndex];
                writeIndex--;
            }
            readIndex--;
        }
        while (writeIndex >= 0) {
            array[writeIndex] = 0;
            writeIndex--;
        }
        return array;
    }
}
