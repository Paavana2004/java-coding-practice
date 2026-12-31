public class Password {
    public static void main(String[] args) {
        char array[] = { 's', 'e', 'c', 'r', 'e', 't', '9', 'x' };
        boolean result = isPasswordHaving8CharactersAndOneDigit(array);
        System.out.println(result);
    }

    static boolean isPasswordHaving8CharactersAndOneDigit(char array[]) {
        if (array.length != 8) {
            return false;
        }
        for (int x : array) {
            if (array.length >= 8 && (x >= '0' && x <= '9')) {
                return true;
            }
        }
        return false;
    }
}
