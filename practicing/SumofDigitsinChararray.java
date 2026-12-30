public class SumofDigitsinChararray {
    public static void main(String[] args) {
        char array[] = { 'a', '3', 'b', '7', '2' };
        int result = sumofAllDigitsinCharacterArray(array);
        System.out.println(result);
    }

    static int sumofAllDigitsinCharacterArray(char[] array) {
        int num = 0;
        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] >= '0' && array[i] <= '9') {
                num = array[i] - '0';
                sum = sum + num;
            }
        }
        return sum;
    }
}
