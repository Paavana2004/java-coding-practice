import java.util.Arrays;

public class InitialstoCapitals {
    public static void main(String[] args) {
        char[] array = { 'r', 'a', 'h', 'u', 'l', ' ', 'd', 'r', 'a', 'v', 'i', 'd' };
        char result[] = makeInitialsintoCapitals(array);
        System.out.println(Arrays.toString(result));
    }

    static char[] makeInitialsintoCapitals(char array[]) {
        array[0] = Character.toUpperCase(array[0]);
        for (int i = 0; i < array.length - 1; i++) {
            if (array[i] == ' ') {
                array[i + 1] = Character.toUpperCase(array[i + 1]);
            }
        }
        return array;
    }
}
