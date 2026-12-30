import java.util.Arrays;

public class Printing {
    public static void main(String[] args) {
        String answer = printingLettersUsingTheirNumbersAside();
        System.out.println(answer);

        reverseVowels();

        boolean answer1 = canConstruct();
        System.out.println(answer1);
    }

    static String printingLettersUsingTheirNumbersAside() {
        StringBuilder result = new StringBuilder();
        String word = "a2b2c";
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            int count = 1;
            if (i + 1 < word.length() && Character.isDigit(word.charAt(i + 1))) {
                count = 0;
                while (i + 1 < word.length() && Character.isDigit(word.charAt(i + 1))) {
                    count = count * 10 + word.charAt(i + 1) - '0';
                    i++;
                }
            }

            for (int j = 0; j < count; j++) {
                result.append(ch);
            }
        }
        return result.toString();
    }

    static void reverseVowels() {
        String word = "beautiful";
        char[] array = word.toCharArray();

        int left = 0;
        int right = array.length - 1;
        while (left < right) {
            if (array[left] != 'a' && array[left] != 'e' && array[left] != 'i' && array[left] != 'o'
                    && array[left] != 'u') {
                left++;
            }
            if (array[right] != 'a' && array[right] != 'e' && array[right] != 'i' && array[right] != 'o'
                    && array[right] != 'u') {
                right--;
            }
            if ((array[left] == 'a' || array[left] == 'e' || array[left] == 'o' || array[left] == 'u'
                    || array[left] == 'i')
                    && (array[right] == 'a' || array[right] == 'e' || array[right] == 'i' || array[right] == 'o'
                            || array[right] == 'u')) {
                char temp = array[left];
                array[left] = array[right];
                array[right] = temp;
                left++;
                right--;
            }
        }
        System.out.println(Arrays.toString(array));
    }

    static boolean canConstruct() {
        String ransomNote = "aa";
        String magazine = "aab";
        int frequency[] = new int[26];
        for (int i = 0; i < ransomNote.length(); i++) {
            int index = ransomNote.charAt(i) - 'a';
            frequency[index]++;
        }

        for (int j = 0; j < magazine.length(); j++) {
            int index = magazine.charAt(j) - 'a';
            frequency[index]--;
            break;
        }
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                return false;
            }
        }
        return true;
    }

    static int firstnotRepeated() {
        String s = "loveleetcode";
        int[] frequency = new int[26];
        for (int i = 0; i < s.length(); i++) {
            for(int )
        }
    }
}
