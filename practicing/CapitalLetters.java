public class CapitalLetters {
    public static void main(String[] args) {
        char array[] = { 'I', 'n', 'd', 'i', 'A', 'N', 'o', '1' };
        int result = getCountOfCapitalLetters(array);
        System.out.println(result);
    }

    static int getCountOfCapitalLetters(char array[]) {
        int count = 0;
        for (int x : array) {
            if (x >= 'A' && x <= 'Z') {
                count++;
            }
        }
        return count;
    }
}
