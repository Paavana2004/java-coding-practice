public class SeparatedSpaces {
    public static void main(String[] args) {
        char[] array = { 'I', ' ', 'l', 'o', 'v', 'e', ' ', 'J', 'a', 'v', 'a' };
        int result = getCountOfSeparatedSpaces(array);
        System.out.println(result);
    }

    static int getCountOfSeparatedSpaces(char[] array) {
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] != ' ' && (i == 0 || array[i - 1] == ' ')) {
                count++;
            }
        }
        return count;
    }
}
