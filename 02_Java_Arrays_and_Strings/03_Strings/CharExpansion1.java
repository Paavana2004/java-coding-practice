public class CharExpansion1 {
    public static void main(String[] args) {
        char[] str = { 'a', 'a', 'a', 'b', 'b', 'c' };
        int result = getCountOfConsecutiveRepeatedCharacters(str);
        System.out.println(result);
    }

    static int getCountOfConsecutiveRepeatedCharacters(char[] array) {
        int count = 1;
        int repeat = 1;
        for (int i = 0; i < array.length - 1; i++) {
            if (array[i] == array[i + 1]) {
                count++;
            } else {
                count = 1;
            }
            if (count > repeat) {
                repeat = count;
            }
        }
        return repeat;
    }
}
