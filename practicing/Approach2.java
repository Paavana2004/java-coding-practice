public class Approach2 {
    // Approach2 - build clean string using string biuilder
    // reason - avoid creating multiple objects while creating cleanded
    // TC -
    // SC -
    public static void main(String[] args) {
        // String input = "A man, a plan, a canal: Panama";
        /*
         * boolean answer = isPalindromeSecondApproach(input);
         * System.out.println(answer);
         * 
         * boolean answer1 = isPalindrome2();
         * System.out.println(answer1);
         */
        boolean answer2 = isPalindrome3();
        System.out.println(answer2);
    }

    static boolean isPalindromeSecondApproach(String input) {
        // convert to lowercase
        input = input.toLowerCase();

        // Use String Builder as it has append() method to avoid craeting new string to
        // get
        StringBuilder cleaned = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char currentCharacter = input.charAt(i);
            if (Character.isLetterOrDigit(currentCharacter)) {
                cleaned.append(currentCharacter);
            }
        }
        System.out.println(cleaned);
        // reverse
        StringBuilder reversed = new StringBuilder(cleaned);
        reversed.reverse();// cleaned is reversed here

        // compare
        return cleaned.toString().equals(reversed.toString());
    }

    static boolean isPalindrome2() {
        String s = "A man, a plan, a canal: Panama";

        String cleaned = "";

        s = s.toLowerCase();

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) >= 'a' && s.charAt(i) <= 'z' || s.charAt(i) >= 'A' && s.charAt(i) <= 'Z'
                    || s.charAt(i) >= '0' && s.charAt(i) <= '9') {
                cleaned += s.charAt(i);
            }
        }

        int left = 0;
        int right = cleaned.length() - 1;
        while (left <= right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;

    }

    static boolean isPalindrome3() {
        String s = "A man, a plan, a canal: Panama";
        int left = 0;
        int right = s.length() - 1;
        s = s.toLowerCase();
        while (left < right) {
            if (!(s.charAt(left) >= 'a' && s.charAt(left) <= 'z'
                    || s.charAt(left) >= '0' && s.charAt(left) <= '9')) {
                left++;
                continue;
            }
            if (!(s.charAt(right) >= 'a' && s.charAt(right) <= 'z'
                    || s.charAt(right) >= '0' && s.charAt(right) <= '9')) {
                right--;
                continue;
            }
            if (s.charAt(right) != s.charAt(left)) {
                return false;
            } else {
                left++;
                right--;
            }
        }
        return true;
    }
}