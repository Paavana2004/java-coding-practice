import java.util.Arrays;

public class RemovingVowel {
    public static void main(String[] args) {
        char array[] = { 'p', 'r', 'o', 'g', 'r', 'a', 'm' };
        char result[] = removeVowelsfromArray(array);
        System.out.println(Arrays.toString(result));
    }

    static char[] removeVowelsfromArray(char[] array) {
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] != 'a' && array[i] != 'e' && array[i] != 'i' && array[i] != 'o' && array[i] != 'u'
                    && array[i] != ' ') {
                count++;
            }
        }

        char result[] = new char[count];
        int j = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] != 'a' && array[i] != 'e' && array[i] != 'i' && array[i] != 'o' && array[i] != 'u') {
                result[j] = array[i];
                j++;
            }
        }
        return result;
    }
}
