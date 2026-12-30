import java.util.Arrays;

public class ReplaceSpaceByUnderScore {
    public static void main(String[] args) {
        char[] array = { 'h', 'i', ' ', 't', 'h', 'e', 'r', 'e' };
        char[] result = replaceSpaceByUnderScore(array);
        System.out.println(Arrays.toString(result));
    }

    static char[] replaceSpaceByUnderScore(char[] array) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == ' ') {
                array[i] = '_';
            }
        }
        return array;
    }
}
