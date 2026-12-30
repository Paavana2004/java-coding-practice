//Problem : Decode Compressed String
//Input : a3b4c2
//output : aaabbbbcc
//Assumption : Everey char is followed by single digit 
//Use String Builder : because we dont know size of the output
//Time Complexity: O(n^2)
//Space Complexity: O(1)

//parsing and string builder
public class DecodeCompString {
    public static void main(String[] args) {
        String input = "33a3b2c";
        /*
         * String word = decode(input);
         * System.out.println(word);
         */

        String word1 = multipleDigits(input);
        System.out.println(word1);
    }

    // Test Method
    static void testDecode(String input) {
        System.out.println("Input: " + input);
        // System.out.println("Output: " + Decode(input));
    }

    // Decode method
    static String decode(String input) {
        StringBuilder answer = new StringBuilder();
        // int number = 0;
        for (int i = 0; i < input.length(); i += 2) {
            // Read chars
            char currentCharacter = input.charAt(i);

            // Read Digit
            int number = input.charAt(i + 1) - '0';// parsing --> converting one format
            // to other
            // number = number * 10 + (input.charAt(i) - '0'); // for all cases
            // append
            for (int count = 1; count <= number; count++) {
                answer.append(currentCharacter);
            }
        }
        return answer.toString();
    }

    static String multipleDigits(String input) {
        StringBuilder answer = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char currentCharacter = '\0';
            if ((input.charAt(i) >= 'a' && input.charAt(i) <= 'z' || input.charAt(i) >= 'A' && input.charAt(i) <= 'Z')
                    && (input.charAt(i + 1) >= '0' && input.charAt(i + 1) <= '9')) {
                currentCharacter = input.charAt(i);
            }
            int number = 0;
            for (int k = i + 1; k < input.length(); k++) {
                if (input.charAt(k) >= '0' && input.charAt(k) <= '9') {
                    number = number * 10 + (input.charAt(k) - '0');
                } else {
                    break;
                }
                i = k - 1;
            }
            for (int count = 0; count < number; count++) {
                answer.append(currentCharacter);
            }
        }
        return answer.toString();
    }

    static String reverseOfmultipleDigits(String input) {
        StringBuilder answer = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            int number = 0;
            if (input.charAt(i) >= '0' && input.charAt(i) <= '9') {
                number = number * 10 + (input.charAt(i) - '0');
            }
            for (int k = i + 1; k < input.length(); k++) {
                if ((input.charAt(i) >= 'a' && input.charAt(i) <= 'z'
                        || input.charAt(i) >= 'A' && input.charAt(i) <= 'Z')) {

                }
            }
        }
    }
}
