public class SameLettersinAnyOrder {
    public static void main(String[] args) {
        char[] array1 = { 's', 'i', 'l', 'e', 'n', 't' };
        char[] array2 = { 'l', 'i', 's', 't', 'e', 'n' };
        boolean result = isArrayHaveExactlySameLettersinAnyOrder(array1, array2);
        System.out.println(result);
    }

    static boolean isArrayHaveExactlySameLettersinAnyOrder(char[] array1, char[] array2) {

        for (int i = 0; i < array1.length; i++) {
            boolean isfound = false;
            for (int j = 0; j < array2.length; j++) {
                if (array1[i] == array2[j]) {
                    isfound = true;
                    break;
                }
            }
            if (!isfound) {
                return false;
            }
        }
    }

}
