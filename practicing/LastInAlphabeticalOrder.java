public class LastInAlphabeticalOrder {
    public static void main(String[] args) {
        char[] array = { 'd', 'o', 'g', 's' };
        char result = getLastLetterThatComesInAplhaBeticalOrder(array);
        System.out.println(result);
    }

    static char getLastLetterThatComesInAplhaBeticalOrder(char[] array) {
        char last = array[0];
        for (int i = 0; i < array.length; i++) {
            if (array[i] > last) {
                last = array[i];
            }
        }
        return last;
    }
}
