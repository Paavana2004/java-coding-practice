import java.util.Arrays;

public class UpperCase {
    public static void main(String[] args) {
        char array[] = { 'c', 'o', 'd', 'e' };
        char result[] = makeLowerCaseLetterstoUpperCase(array);
        System.out.println(Arrays.toString(result));

    }

    static char[] makeLowerCaseLetterstoUpperCase(char[] array) {
        for (int i = 0; i < array.length; i++) {
            array[i] = (char) (array[i] - 32);
        }
        return array;
    }
}
