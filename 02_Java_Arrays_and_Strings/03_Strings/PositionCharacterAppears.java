import java.util.Arrays;

public class PositionCharacterAppears {
    public static void main(String[] args) {
        char array[] = { 'h', 'e', 'l', 'l', 'o' };
        int result[] = getIndexofGivenCharacter(array);
        System.out.println(Arrays.toString(result));
    }

    static int[] getIndexofGivenCharacter(char[] array) {
        int count = 0;
        for (int j = 0; j < array.length; j++) {
            if (array[j] == 'l') {
                count++;
            }
        }
        int result[] = new int[count];
        int j = 0;
        for (int index = 0; index < array.length; index++) {
            if (array[index] == 'l') {
                result[j] = index;
                j++;
            }
        }
        return result;
    }
}
