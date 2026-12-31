public class CapitalLettersinArray {
    public static void main(String[] args) {
        char[] array = { 'I', 'n', 'd', 'i', 'a', 'N', 'o', '1' };
        int result = getCountofCapitalLetters(array);
        System.out.println(result);
    }

    static int getCountofCapitalLetters(char[] array) {
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] >= 'A' && array[i] <= 'Z') {
                count++;
            }
        }
        return count;
    }
}
