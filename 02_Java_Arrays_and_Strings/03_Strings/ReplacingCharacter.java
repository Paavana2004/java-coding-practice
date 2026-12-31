import java.util.Arrays;

public class ReplacingCharacter {
    public static void main(String[] args) {
        char[] array = { 'h', 'i', ' ', 't', 'h', 'e', 'r', 'e' };
        char[] result = replaceSpacebyUnderscore(array);
        System.out.println(Arrays.toString(result));
    }

    static char[] replaceSpacebyUnderscore(char[] array) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == ' ') {
                array[i] = '_';
            }
        }
        return array;
    }
}
