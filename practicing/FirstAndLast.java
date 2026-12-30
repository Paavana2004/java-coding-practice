import java.util.Arrays;

public class FirstAndLast {
    public static void main(String[] args) {
        char[] array = { 'm', 'a', 'n', 'g', 'o' };
        char result[] = getFirstandLastElement(array);
        System.out.println(Arrays.toString(result));
    }

    static char[] getFirstandLastElement(char[] array) {
        return new char[] { array[0], array[array.length - 1] };
    }
}
