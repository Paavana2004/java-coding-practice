public class CharacterAppearance {
    public static void main(String[] args) {
        char array[] = { 'b', 'a', 'n', 'a', 'n', 'a' };
        int result = getCountOfRepeatedCharacters(array);
        System.out.println(result);
    }

    static int getCountOfRepeatedCharacters(char array[]) {
        int count = 0;
        for (char ch = 0; ch < array.length; ch++) {
            if (array[ch] == 'a') {
                count++;
            }
        }
        return count;
    }
}
