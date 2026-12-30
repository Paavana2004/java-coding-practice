import java.util.Arrays;

public class AddTwoArrays {
    public static void main(String[] args) {
        char[] array1 = { 'r', 'a', 'm' };
        char[] array2 = { 'k', 'u', 'm', 'a', 'r' };
        char[] result = displayFullName(array1, array2);
        System.out.println(Arrays.toString(result));
    }

    static char[] displayFullName(char[] array1, char[] array2) {
        char[] newArray = new char[array1.length + array2.length + 1];
        int index = 0;
        for (int i = 0; i < array1.length; i++) {
            newArray[index] = array1[i];
            index++;
        }
        newArray[index] = ' ';
        index++;
        for (int j = 0; j < array2.length; j++) {
            newArray[index] = array2[j];
            index++;
        }
        return newArray;
    }
}
