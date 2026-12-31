public class Password2 {
    public static void main(String[] args) {
        char[] password = { 'a', 'a', 'a', 'a', 'a', 'a', 'a' };
        boolean result = isPasswordValid(password);
        System.out.println(result);
    }

    static boolean isPasswordValid(char[] password) {
        boolean isUppercaseFound = false;
        boolean isLowercaseFound = false;
        boolean isSpecialcaseFound = false;
        boolean isDigitFound = false;
        boolean isLengthFound = false;

        for (int i = 0; i < password.length; i++) {
            if (password.length == 8) {
                isLengthFound = true;
            }
            if (password[i] >= 'A' && password[i] <= 'Z') {
                isUppercaseFound = true;
                continue;
            }
            if (password[i] >= 'a' && password[i] <= 'z') {
                isLowercaseFound = true;
                continue;
            }
            if (password[i] >= '0' && password[i] <= '9') {
                isDigitFound = true;
                continue;
            }
            if (password[i] == '*' || password[i] == '/' || password[i] == ' ' || password[i] == '.'
                    || password[i] == ',') {
                isSpecialcaseFound = true;
                continue;
            }
        }
        if (isDigitFound == true && isLowercaseFound == true && isSpecialcaseFound == true
                && isUppercaseFound == true && isLengthFound == true) {
            System.out.println("Valid Password.");
            return true;
        } else {
            System.out.println("Invalid Password.");
            if (!isLengthFound) {
                System.out.println("Password has No 8 characters.");
            }
            if (!isUppercaseFound) {
                System.out.println("UpperCase not Found.");
            }
            if (!isDigitFound) {
                System.out.println("Digit Not Found.");
            }
            if (!isLowercaseFound) {
                System.out.println("Lowercase Not Found.");
            }
            if (!isSpecialcaseFound) {
                System.out.println("Special Case Not Found.");
            }

        }
        return false;
    }
}
