public class Dhurandar3 {
    public static void main(String[] args) {
        String msg = "Hi Hamza, How are you?";
        char[] array = msg.toCharArray();
        // displayTheMessage(array);

        System.out.println();
        /*
         * miniEncryption2(array);
         * displayTheMessage(array);
         */
        miniEncryption3(array);
        displayTheMessage(array);
        System.out.println();

        miniDecryption1(array);
        displayTheMessage(array);
    }

    static void displayTheMessage(char[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
        }
    }

    static char[] miniEncryption1(char[] array){
        for(int i = 0; i < array.length; i++){
            if(array[i] == 'a' || array[i] == 'A' || array[i] == 'e' || array[i] == 'E'|| array[i] == 'i' || array[i] == 'I' || array[i] == 'o' || array[i] = 'O' || array[i] == 'u' || array[i] == 'U' ){
                array[i] = '*';
            }
        }
    }

    static char[] miniEncryption2(char[] array) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == 'a' || array[i] == 'A') {
                array[i] = '*';
            }
            if (array[i] == 'i' || array[i] == 'I') {
                array[i] = '$';
            }
            if (array[i] == 'o' || array[i] == 'O') {
                array[i] = '#';
            }
            if (array[i] == 'H' || array[i] == 'h') {
                array[i] = '.';
            }
            if (array[i] == 'm' || array[i] == 'M') {
                array[i] = ' ';
            }
            if (array[i] == 'r' || array[i] == 'R') {
                array[i] = '/';
            }
            if (array[i] == 'w' || array[i] == 'W') {
                array[i] = '@';
            }
            if (array[i] == 'y' || array[i] == 'Y') {
                array[i] = '&';
            }
        }
        return array;
    }

    static void miniEncryption3(char[] array) {
        for (int i = 0; i < array.length; i++) {
            array[i] = (char) (array[i] + 5 + (array.length - i));
        }

    }

    static void miniDecryption1(char[] array) {
        for (int i = 0; i < array.length; i++) {
            array[i] = (char) (array[i] - 5 - (array.length - i));
        }
    }
}
