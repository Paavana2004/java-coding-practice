import java.util.Arrays;

public class ToUpperCase {
    public static void main(String[] args) {
        char[] array = { 'c', 'o', 'd', 'e' };
        char result[] = convertLowertoUpperCase(array);
        System.out.println(Arrays.toString(result));
    }

    static char[] convertLowertoUpperCase(char[] array) {
        char result[] = new char[array.length];
        for (int i = 0; i < array.length; i++) {
            result[i] = (char) (array[i] - 32);
        }
        return result;
    }
}
