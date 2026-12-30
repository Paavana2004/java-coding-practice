import java.util.Arrays;

public class RedGreenBlue {
    public static void main(String[] args) {
        char[] array = { 'R', 'G', 'G', 'Y', 'R', 'G' };
        int result[] = getCountofRedGreenBlue(array);
        System.out.println(Arrays.toString(result));
    }

    static int[] getCountofRedGreenBlue(char[] array) {
        int countOfRed = 0;
        int countOfYellow = 0;
        int countOfGreen = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] == 'R') {
                countOfRed++;
            } else if (array[i] == 'Y') {
                countOfYellow++;
            } else if (array[i] == 'G') {
                countOfGreen++;
            }
        }
        return new int[] { countOfRed, countOfGreen, countOfYellow };
    }
}
