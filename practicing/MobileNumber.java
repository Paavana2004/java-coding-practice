public class MobileNumber {
    public static void main(String[] args) {
        char array[] = { '9', '8', '4', '5', '0', '1', '2', '3', '4', '5' };
        boolean result = isArrayMobileNumber(array);
        System.out.println(result);
    }

    static boolean isArrayMobileNumber(char[] array) {
        if (array.length != 10) {
            return false;
        }
        for (int i = 0; i < array.length; i++) {
            if (array[i] < '0' || array[i] > '9') {
                return false;
            }
        }
        return true;
    }
}
