public class ManyTimesCharactersAppear {
    public static void main(String[] args) {
        char[] array = { 'b', 'a', 'n', 'a', 'n', 'a' };
        int result = getCountofrepeatedCharacter(array, 'a');
        System.out.println(result);
    }

    static int getCountofrepeatedCharacter(char[] array, char value) {
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == 'a') {
                count++;
            }
        }
        return count;
    }
}
