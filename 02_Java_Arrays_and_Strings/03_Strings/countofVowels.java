import java.util.Arrays;

public class countofVowels {
    public static void main(String[] args) {
        char array[] = { 'a', 'p', 'p', 'l', 'e' };
        int result[] = getCountofVowelsandConsonants(array);
        System.out.println(Arrays.toString(result));
    }

    static int[] getCountofVowelsandConsonants(char array[]) {
        int countOfVowels = 0;
        int countOfConsonants = 0;
        for (char ch = 0; ch < array.length; ch++) {
            if (array[ch] == 'a' || array[ch] == 'e' || array[ch] == 'i' || array[ch] == 'o' || array[ch] == 'u') {
                countOfVowels++;
            } else {
                countOfConsonants++;
            }

        }
        return new int[] { countOfVowels, countOfConsonants };
    }
}
