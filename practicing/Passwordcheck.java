public class Passwordcheck {
    public static void main(String[] args) {
        char[] array = { 's', 'e', 'c', 'r', 'e', 't', '9', 'x' };
        boolean result = isPasswordValid(array);
        System.out.println(result);
    }

    static boolean isPasswordValid(char[] array) {
        boolean isFoundlength = false;
        boolean isFoundUpperCase = false;
        boolean isFoundLowerCase = false;
        boolean isFoundSpecialCase = false;
        boolean isFoundDigit = false;

        for (int i = 0; i < array.length; i++) {
            if (array.length == 8) {
                isFoundlength = true;
            }
            if (array[i] >= 'A' && array[i] <= 'Z') {
                isFoundUpperCase = true;
            }
            if (array[i] >= 'a' && array[i] <= 'z') {
                isFoundLowerCase = true;
            }
            if (array[i] >= '0' && array[i] <= '9') {
                isFoundDigit = true;
            }
            if (array[i] == '*' || array[i] == '/' || array[i] == ' ' || array[i] == '.'
                    || array[i] == ',') {
                isFoundSpecialCase = true;

            }
        }

        if (isFoundDigit == true && isFoundLowerCase == true && isFoundUpperCase == true && isFoundlength == true
                && isFoundSpecialCase == true) {
            return true;
        } else {
            System.out.println("Invalid Password.");
            if (!isFoundDigit) {
                System.out.println("Digit Not Found.");
            }
            if (!isFoundLowerCase) {
                System.out.println("LowerCase Not Found.");
            }
            if (!isFoundSpecialCase) {
                System.out.println("SpecialCase Not Found.");
            }
            if (!isFoundUpperCase) {
                System.out.println("UpperCase Not Found.");
            }
            if (!isFoundlength) {
                System.out.println("Invalid Length.");
            }
        }
        return false;
    }
}
