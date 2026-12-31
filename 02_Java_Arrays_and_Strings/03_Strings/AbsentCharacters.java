import java.util.Arrays;

public class AbsentCharacters {
    public static void main(String[] args) {
        char[] array1 = { 'a', 'b', 'c', 'd' };
        char[] array2 = { 'b', 'd' };
        char[] result = displayNotPresentCharacters(array1, array2);
        System.out.println(Arrays.toString(result));
    }

    static char[] displayNotPresentCharacters(char[] array1, char[] array2) {
        int count = 0;
        for (int i = 0; i < array1.length; i++) {
            boolean found = false;
            for (int j = 0; j < array2.length; j++) {
                if (array1[i] == array2[j]) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                count++;
            }
        }
        char[] result = new char[count];
        int index = 0;
        for (int i = 0; i < array1.length; i++) {
            boolean found = false;
            for (int j = 0; j < array2.length; j++) {
                if (array1[i] == array2[j]) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                result[index] = array1[i];
                index++;
            }
        }
        return result;
    }
}