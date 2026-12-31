import java.util.Arrays;

public class FirstandLastCharacter {
    public static void main(String[] args) {
        char array[] = { 'm', 'a', 'n', 'g', 'o' };
        char[] result = getFirstandLastArray(array);
        System.out.println(Arrays.toString(result));
    }

    static char[] getFirstandLastArray(char[] array) {
        return new char[] { array[0], array[array.length - 1] };
    }
}
