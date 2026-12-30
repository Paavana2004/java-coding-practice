import java.util.Arrays;

public class MovedOneStepForward {
    public static void main(String[] args) {
        char[] array = { 'c', 'a', 't', 'z' };
        char[] result = moveEachLetterOneStepForward(array);
        System.out.println(Arrays.toString(result));
    }

    static char[] moveEachLetterOneStepForward(char[] array) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == 'z') {
                array[i] = 'a';
            } else {
                array[i]++;
            }
        }
        return array;
    }
}
