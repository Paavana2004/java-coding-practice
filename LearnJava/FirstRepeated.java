public class FirstRepeated {
    public static void main(String[] args) {
        char array[] = { 'c', 'a', 't', 'c', 'a' };
        char result = getFirstRepeatedCharacter(array);
        System.out.println(result);
    }

    static char getFirstRepeatedCharacter(char[] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] == array[j]) {
                    return array[i];
                }
            }
        }
        return 0;
    }
}