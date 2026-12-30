public class PalindromeCharacter {
    public static void main(String[] args) {
        char[] array = { 'm', 'a', 'd', 'a', 'm' };
        boolean result = isArrayPalindrome(array);
        System.out.println(result);
    }

    static boolean isArrayPalindrome(char[] array) {
        char[] originalArray = Copy.array();
        char[] secondArray = new char[array.length];
        int j = 0;
        for (int i = array.length - 1; i >= 0; i--) {
            secondArray[j] = array[i];
            j++;
        }
        int k = 0;
        for (int index = 0; index < array.length; index++) {
            originalArray[k] = array[index];
            k++;
        }
        if (secondArray[] == originalArray[]) {
            return true;
        }
        return false;
    }
}
