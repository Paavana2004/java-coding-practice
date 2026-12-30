public class SpacesCount {
    public static void main(String[] args) {
        char[] array = { 'I', ' ', 'l', 'o', 'v', 'e', ' ', 'J', 'a', 'v', 'a' };
        int result = getCountOfWords(array);
        System.out.println(result);
    }

    static int getCountOfWords(char[] array) {
        int count = 1; // 1 yaake andre space ginna munche ondh one word iruthe adhu consider aagbeku
                       // and end alli kuda ondh word iruthe adhu consider aagbeku
        for (int i = 0; i < array.length; i++) {
            if (array[i] == ' ') {
                count++;
            }
        }
        return count;
    }
}
