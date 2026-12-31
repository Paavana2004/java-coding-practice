
import java.util.*;

public class VowelsConsonants {
    public static void main(String[] args) {
        char[] array = { 'a', 'p', 'p', 'l', 'e' };
        int result[] = getCountOfVowelsConsonants(array);
        System.out.println(Arrays.toString(result));
    }

    static int[] getCountOfVowelsConsonants(char[] array) {
        int countOfVowels = 0;
        int countOfConsonants = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == 'a' || array[i] == 'e' || array[i] == 'i' | array[i] == 'o' || array[i] == 'u') {
                countOfVowels++;
            } else {
                countOfConsonants++;
            }
        }
        return new int[] { countOfVowels, countOfConsonants };
    }
}
