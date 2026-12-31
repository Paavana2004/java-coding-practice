public class AtleastOneDigit5 {
    public static void main(String[] args) {
        char array[] = { 'p', 'a', 's', 's', '1' };
        boolean result = isArrayContainsDigit(array);
        System.out.println(result);
    }

    static boolean isArrayContainsDigit(char[] array) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] >= '0' && array[i] <= '9') {
                return true;
            }
        }
        return false;
    }
}
