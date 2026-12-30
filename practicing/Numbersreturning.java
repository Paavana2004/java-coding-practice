public class Numbersreturning {
    public static void main(String[] args) {
        int array1[] = { 1, 4, 6, 8, 10 };
        int array2[] = { 4, 8, 12 };

    }

    static int[] getNumbersinFirstArraynotPresentinSecondOne(int array1[], int array2[]) {
        int count = 0;
        int result[] = new int[array1.length];
        for (int i = 0; i < array1.length; i++) {
            for (int j = 0; j < array2.length; j++) {
                if (array1[i] == array2[j]) {
                    break;
                } else {

                    result[i] = array1[i];
                }
            }
        }
        return result;
    }
}
