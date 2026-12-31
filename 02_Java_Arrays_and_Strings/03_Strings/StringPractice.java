import java.util.Arrays;

public class StringPractice {
    public static void main(String[] args) {

        String word = "Java Programming";
        String greet = "Hello World";

        declaringString();

        int lengthOfWord = getLengthOfWord(word);
        System.out.println("The Length Of the word is : " + lengthOfWord);

        int lengthOfGreet = getLengthOfGreet(greet);
        System.out.println("The length of greet is : " + lengthOfGreet);

        char ch = accessingCharacterIndex();
        System.out.println("The First Character is : " + ch);

        char lastCharacter = accessingLastIndex();
        System.out.println("The Last Character of Word is : " + lastCharacter);

        char charAtIndex = accessingCharaterAtExactIndex();
        System.out.println("The Word at the index 3 is : " + charAtIndex);

        System.out.println();

        System.out.println("Printing each Character Of Word : ");
        printEachCharacterOfWord();

        int[] findingIndex = getFirstAndLastIndexOfWord();
        System.out.println("The First and Last Index of Word : " +
                Arrays.toString(findingIndex));

        convertLowerCaseToUpperCase();

        convertUpperCaseToLowerCase();

        boolean checkingEqual = isWord1equalsToWord2();
        System.out.println("Is Word 1 equals to word 2 --> " + checkingEqual);

        int ignoredCase = compareIgnoringCase();
        System.out.println("The Ignored Cases are : " + ignoredCase);

        boolean contains = checkisthereAword();
        System.out.println("Is there a sub word in a word --> " + contains);

        boolean startswith = checkisthereAword2();
        System.out.println("Does the word starts with given sub word --> " +
                startswith);

        boolean endswith = checkisthereAword3();
        System.out.println("Does the word ends with given sub word --> " + endswith);

        String extract = extracting();
        System.out.println("The word Extracted using SubString : " + extract);

        char[] space = leadingAndTrailingSpaces();
        System.out.println("Removing spaces : " + Arrays.toString(space));

        String replacedWord = replacingLetters();
        System.out.println("The replaced Word is : " + replacedWord);

        int firstInedexofA = findFirstIndexOfA();
        System.out.println("The first Index of 'a' in banana is : " +
                firstInedexofA);

        int LastIndexofA = findlastIndexOfA();
        System.out.println("The last Index of 'a' in banana is : " + LastIndexofA);

        boolean result = checkStringisEmptyorNot();
        System.out.println("Is the String empty? --> " + result);

        String joinedWord = joinTwoDifferentStrings();
        System.out.println("Two Strings are Joined : " + joinedWord);

        boolean result1 = isWord1equalsToWord3();
        System.out.println("Is two words are equal --> " + result1);

        char[] array = new char[5];

        for (int i = 0; i < array.length; i++) {
            System.out.print((int) array[i] + " ");
        }

        System.out.println();

        char[] word1 = { 'a', 'b', 'c' };
        printingCharacters(word1);

        System.out.println();

        int length = findingLengthofCahracterArray(word1);
        System.out.println(length);

        System.out.println();

        printCharactersByUsingAsci();

        System.out.println();

        printDefaultValueswithCharacters();
        System.out.println();

        initializationOfString();

        char[] temporary = { 'A', 'B', 'C', 'D' };
        System.out.println(temporary);

        int[] array5 = { 1, 3, 4, 5 };
        System.out.println(array5);

        System.out.println(word);

        String emoji = "😁";// two character values //number of utf - 16 code points
        System.out.println(emoji.length());

        changeAtoB();

        changeBtoA();

        changeAtoa();

        changeaToA();

        IscharacterUpperOrLowerCase();

        printEvenIndices();

        printMiddleCharacters();

        printOddIndex();

        printAsciiValueOfNumbers();

        int count = countOfVowels();
        System.out.println(count);

        int countOfUpper = getCountOfUpperCase();
        System.out.println(countOfUpper);

        int countOfDigits = getCountOfDigits();
        System.out.println(countOfDigits);

        int countOfSpecialCases = getCountOfSpecialCharacters();
        System.out.println("The count Of Special Cases :" + countOfSpecialCases);

        int countOfOccurences = getCountOfOccurences('a');
        System.out.println("The count Of Occurences of a is : " + countOfOccurences);

        char largestCharacter = findLargestCharacter();
        System.out.println("The largest Character is : " + largestCharacter);

        char[] arrayResult = replaceVowelsWithStar();
        printingCharacters(arrayResult);
        System.out.println();

        convertingStringtoArray();

        comparingEqualOrNot();

        comparingByIgnoringCase();

        /*
         * String snt = reverseString();
         * System.out.println(snt);
         */

        char[] reverseArray = reverseCharacterArray();
        System.out.println(Arrays.toString(reverseArray));

        boolean check = checkPalindrome();
        System.out.println(check);

        String answer = converttoUpperCase();
        System.out.println(answer);

        boolean val = checkStringStartswithGivenWord();
        System.out.println(val);

        boolean val1 = checkStringEndswithGivenWord();
        System.out.println("The rseult is :" + val1);

        /*
         * String words = subStringQuestion(2, 5);
         * System.out.println(words);
         * 
         * String newWord = replacingCharacters('a', 'o');
         * System.out.println(newWord);
         */
        // int index = findFirstOccurenceIndex();
        // System.out.println(index);

        System.out.println("The count of frequently repeated characters are :  ");
        getCountOfFrequentlyRepeated();

        getIndexOf();
        System.out.println("Reached join method");

        String val15 = usingJoinMethod();
        System.out.println(val15);

        print5Times();

        convertIntegerToString();

        usingReplaceAll();

        char letter = findMaximumCharacter();
        System.out.println(letter);

        char letter1 = findMinimumRepeatedCharacter();
        System.out.println(letter1);

        printDuplicateCharacters();

        regularExpression();

        quantifiers();

        builderAndBufferOfString();

        extractGmail();

        checkStringisHexaDecimal();

        checkDateFormat();

        removeSpecialCharacters();

        removeSpaces();

        int countOfwords = countOfWords();
        System.out.println(countOfwords);

        char vals = printFirstNonRepeatingCharacter();
        System.out.println(vals);

        reverseVowels();

        testCasesForPalindrome();

        boolean res = isPlaindrome();
        System.out.println(res);
    }

    static void declaringString() {
        String name = "Paavana";
        String city = "Hassan";
        System.out.println("Name : " + name);
        System.out.println("City : " + city);
    }

    static int getLengthOfWord(String word) {
        return word.length();
    }

    static int getLengthOfGreet(String greet) {
        return greet.length();
    }

    static char accessingCharacterIndex() {
        String word = "COMPUTER";
        return word.charAt(0);
    }

    static char accessingLastIndex() {
        String word = "COMPUTER";
        return word.charAt(word.length() - 1);
    }

    static char accessingCharaterAtExactIndex() {
        String word = "PROGRAMMING";
        return word.charAt(3);
    }

    static void printEachCharacterOfWord() {
        String word = "Java";
        for (int i = 0; i < word.length(); i++) {
            System.out.println(word.charAt(i));
        }
    }

    static int[] getFirstAndLastIndexOfWord() {
        String word = "DEVELOPER";
        int firstIndex = 0;
        int lastIndex = 0;
        for (int i = 0; i < word.length(); i++) {
            if (i == 0) {
                firstIndex = i;

            }
            if (i == word.length() - 1) {
                lastIndex = i;
            }
        }
        return new int[] { firstIndex, lastIndex };
    }

    static void convertLowerCaseToUpperCase() {
        String word = "java";
        System.out.println("The word is converted into UpperCase : " + word.toUpperCase());
    }

    static void convertUpperCaseToLowerCase() {
        String word = "JAVA";
        System.out.println("The word is converted into LowerCase : " + word.toLowerCase());
    }

    static boolean isWord1equalsToWord2() {
        String word1 = "Java";
        String word2 = "java";
        String word3 = new String("Java");

        if (word1.equalsIgnoreCase(word2)) {
            return true;
        }
        return false;
    }

    static boolean isWord1equalsToWord3() {
        String word1 = "Java";
        String word3 = new String("Java");
        if (word1 == word3) {
            return true;
        }
        return false;
    }

    // compareTo()
    // compares two strings lexicographically
    // returns integer
    // 0 ---> of strings are equal
    // < 0 ---> first string comes before second string
    // >0 ---> first comes after second
    // comparison is based on unicode values
    static int compareIgnoringCase() {
        String word1 = "Java";
        String word2 = "oava";
        return word1.compareTo(word2);
    }

    static boolean checkisthereAword() {
        String word = "Programming";
        if (word.contains("gram")) {
            return true;
        }
        return false;
    }

    static boolean checkisthereAword2() {
        String word = "Computer";
        if (word.startsWith("Com")) {
            return true;
        }
        return false;
    }

    static boolean checkisthereAword3() {
        String word = "Computer";
        if (word.endsWith("ter")) {
            return true;
        }
        return false;
    }

    static String extracting() {
        String word = "Java Programming";
        return word.substring(8, 12);
    }

    // Helps to remove leading and trialing spaces in a string
    static char[] leadingAndTrailingSpaces() {
        String word = "  Hello  ";
        // return word.trim();
        char[] array = { ' ', ' ', 'h', 'e', 'l', 'l', 'o', ' ', ' ' };
        char[] result = new char[array.length];
        int index = 0;
        int i = 0;
        while (i < array.length) {
            if (array[i] != ' ') {
                result[index] = array[i];
                index++;
            }
            i++;
        }
        return Arrays.copyOf(result, index);

    }

    static String replacingLetters() {
        String word = "banana";
        return word.replace('a', 'o');
    }

    static int findFirstIndexOfA() {
        String word = "banana";
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == 'a') {
                return i;
            }
        }
        return -1;
    }

    static int findlastIndexOfA() {
        String word = "banana";
        int Lastindex = 0;
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == 'a') {
                Lastindex = i;
            }
        }
        return Lastindex;
    }

    static boolean checkStringisEmptyorNot() {
        String word = "";
        if (word.isEmpty() && word.isBlank()) {
            return true;
        }
        return false;
    }

    static String joinTwoDifferentStrings() {
        String word1 = "Hello ";
        String word2 = "World";
        return word1.concat(word2);
    }

    static void printingCharacters(char[] word) {
        for (int i = 0; i < word.length; i++) {
            System.out.print(word[i]);
        }
    }

    static int findingLengthofCahracterArray(char[] word) {
        return word.length;
    }

    static void printCharactersByUsingAsci() {
        char[] temp = { 65, 66, 67, 68 };
        for (int i = 0; i < temp.length; i++) {
            System.out.print(temp[i] + " ");
        }
    }

    static void printDefaultValueswithCharacters() {
        char[] word = new char[5];
        word[0] = 'A';
        word[1] = 'B';
        for (int i = 0; i < word.length; i++) {
            System.out.print(word[i] + " ");
        }
    }

    static void initializationOfString() {
        String name = "Paavana";
        System.out.println(name);
        System.out.println(name.length());
    }

    static void changeAtoB() {
        char ch = 'A';
        char value = (char) (ch + 1);
        System.out.println(value);
    }

    static void changeBtoA() {
        char ch = 'B';
        char value = (char) (ch - 1);
        System.out.println(value);
    }

    static void changeAtoa() {
        char ch = 'A';
        char value = (char) (ch + 32);
        System.out.println(value);
    }

    static void changeaToA() {
        char ch = 'a';
        char value = (char) (ch - 32);
        System.out.println(value);
    }

    static void IscharacterUpperOrLowerCase() {
        char ch = 'A';
        if (ch >= 'A' && ch <= 'Z') {
            System.out.println(ch + " Character is Uppercase.");
        } else if (ch >= 'a' && ch <= 'z') {
            System.out.println(ch + " Character is LowerCase.");
        }
    }

    static void printEvenIndices() {
        String word = "Paavana";
        for (int index = 0; index < word.length(); index++) {
            if (index % 2 == 0) {
                System.out.println("The even indices " + word.charAt(index));
            }
        }

        char[] array = word.toCharArray();
        for (int i = 0; i < array.length; i++) {
            if (i % 2 == 0) {
                System.out.println(array[i]);
            }
        }
    }

    static void printMiddleCharacters() {
        String name = "Java";
        char[] array = name.toCharArray();
        if (array.length % 2 != 0) {
            int value = array.length / 2;
            System.out.println(array[value]);
        } else {
            int value = array.length / 2;
            System.out.println(array[value - 1] + " " + array[value]);
        }

        if (name.length() % 2 != 0) {
            int num = name.length() / 2;
            System.out.println(name.charAt(num));
        } else {
            int num = name.length() / 2;
            System.out.println(name.charAt(num - 1) + " " + name.charAt(num));
        }
    }

    static void printOddIndex() {
        String name = "Paavana";
        char[] array = name.toCharArray();
        for (int i = 0; i < array.length; i++) {
            if (i % 2 == 1) {
                System.out.println(array[i]);
            }
        }
        for (int index = 0; index < name.length(); index++) {
            if (index % 2 == 1) {
                char value = name.charAt(index);
                System.out.println(value);
            }
        }
    }

    static void printAsciiValueOfNumbers() {
        String digits = "0123456789";
        char[] array = digits.toCharArray();
        for (int ch = 0; ch < array.length; ch++) {
            System.out.println((int) (array[ch]));
        }

        for (int i = 0; i < digits.length(); i++) {
            System.out.println((int) digits.charAt(i));
        }
    }

    static int countOfVowels() {
        String name = "Paavana";
        char[] array = name.toCharArray();
        int countOfVowels = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] == 'a' || array[i] == 'o' || array[i] == 'e' || array[i] == 'i'
                    || array[i] == 'u') {
                countOfVowels++;
            }
        }

        for (int i = 0; i < name.length(); i++) {
            if (name.charAt(i) == 'a' || name.charAt(i) == 'o' || name.charAt(i) == 'e' || name.charAt(i) == 'i'
                    || name.charAt(i) == 'u') {
                countOfVowels++;
            }
        }
        return countOfVowels;
    }

    static int getCountOfUpperCase() {
        String name = "Paavana Gowda";
        char[] array = name.toCharArray();
        int countOfUpperCase = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] >= 'A' && array[i] <= 'Z') {
                countOfUpperCase++;
            }
        }
        for (int i = 0; i < name.length(); i++) {
            if (name.charAt(i) >= 'A' && name.charAt(i) <= 'Z') {
                countOfUpperCase++;
            }
        }
        return countOfUpperCase;
    }

    static int getCountOfDigits() {
        String digits = "Pa0ava1na15at2004";
        int countOfDigits = 0;
        for (int i = 0; i < digits.length(); i++) {
            if (digits.charAt(i) >= '0' && digits.charAt(i) <= '9') {
                countOfDigits++;
            }
        }
        char[] array = digits.toCharArray();
        for (int i = 0; i < array.length; i++) {
            if (array[i] >= '0' && array[i] <= '9') {
                countOfDigits++;
            }
        }
        return countOfDigits;
    }

    static int getCountOfSpecialCharacters() {
        char[] array = { 'a', '1', '@', 'A', '*', '$' };
        int count = 0;
        /*
         * for (int i = 0; i < array.length; i++) {
         * if (!((array[i] >= 'A' && array[i] <= 'Z')
         * || (array[i] >= 'a' && array[i] <= 'z')
         * || (array[i] >= '0' && array[i] <= '9')
         * || (array[i] == ' '))) {
         * count++;
         * }
         * }
         */
        String name = "a1$*A&";
        for (int i = 0; i < name.length(); i++) {
            if (!((name.charAt(i) >= 'A' && name.charAt(i) <= 'Z')
                    || (name.charAt(i) >= 'a' && name.charAt(i) <= 'z')
                    || (name.charAt(i) >= '0' && name.charAt(i) <= '9')
                    || (name.charAt(i) == ' '))) {
                count++;
            }
        }
        return count;
    }

    static int getCountOfOccurences(char target) {
        // char[] array = { 'J', 'a', 'v', 'a' };
        int count = 0;
        /*
         * for (int i = 0; i < array.length; i++) {
         * if (array[i] == 'a') {
         * count++;
         * }
         * }
         */

        String name = "Java";
        for (int i = 0; i < name.length(); i++) {
            if (name.charAt(i) == 'a') {
                count++;
            }
        }
        return count;
    }

    static char findLargestCharacter() {
        char[] array = { 'P', 'a', 'a', 'v', 'a', 'n', 'a' };
        /*
         * char largest = array[0];
         * for (int i = 0; i < array.length; i++) {
         * if (array[i] > largest) {
         * largest = array[i];
         * }
         * }
         */
        String name = "Paavana";
        char largest = name.charAt(0);
        for (int i = 0; i < name.length(); i++) {
            if (name.charAt(i) > largest) {
                largest = name.charAt(i);
            }
        }
        return largest;
    }

    static char[] replaceVowelsWithStar() {
        char array[] = { 'P', 'a', 'a', 'v', 'a', 'n', 'a' };
        for (int i = 0; i < array.length; i++) {
            if (array[i] == 'a') {
                array[i] = '*';
            }
        }
        return array;
    }

    static String reverseString() {
        String word = "Hello World";
        String newWord = new String();
        for (int i = 0; i < word.length(); i++) {
            int leftIndex = 0;
            int rightIndex = i - 1;

            while (leftIndex < rightIndex) {
                newWord += word.charAt(rightIndex);
            }
        }
        return newWord;
    }

    static void convertingStringtoArray() {
        String name = "Paavana";
        char[] array = name.toCharArray();
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    static void comparingEqualOrNot() {
        String word = "Java";
        String word1 = "Java";
        String word2 = "java";
        System.out.println(word1.equals(word1));
        System.out.println(word.equals(word2));
    }

    static void comparingByIgnoringCase() {
        String word = "Java";
        String word1 = "Java";
        String word2 = "java";
        System.out.println(word.equalsIgnoreCase(word1));
        System.out.println(word.equalsIgnoreCase(word2));
    }

    static char[] reverseCharacterArray() {
        char[] array = { 'P', 'a', 'a', 'v', 'a', 'n', 'a' };
        char[] result = new char[array.length];
        int writeIndex = 0;
        for (int i = array.length - 1; i >= 0; i--) {
            result[writeIndex] = array[i];
            writeIndex++;
        }
        return result;
    }

    static boolean checkPalindrome() {
        String word = "madamw";
        int leftIndex = 0;
        int rightIndex = word.length() - 1;
        while (leftIndex < rightIndex) {
            if (word.charAt(leftIndex) != word.charAt(rightIndex)) {
                return false;
            }
            leftIndex++;
            rightIndex--;
        }
        return true;
    }

    static String converttoUpperCase() {
        String name = "Paavana";
        char[] array = name.toCharArray();
        for (int i = 0; i < array.length; i++) {
            if (array[i] >= 'a' && array[i] <= 'z') {
                array[i] = (char) (array[i] - 32);
            }
        }
        String word = new String(array);
        return word;
    }

    static boolean checkStringStartswithGivenWord() {
        String word = "Paavh";
        String name = "Paavana";
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) != name.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    static boolean checkStringEndswithGivenWord() {
        String word = "vana";
        String name = "Paavana";
        int i = word.length() - 1;
        int j = name.length() - 1;
        while (i > 0 && j > 0) {
            if (word.charAt(i) != name.charAt(j)) {
                return false;
            }
            i--;
            j--;
        }
        return true;
    }

    // substring begin and end or substringRange
    static String subStringQuestion(int beginIndex, int endIndex) {
        String name = "Paavana";
        String word = "";
        for (int i = beginIndex; i < endIndex + 1; i++) {
            word = word + name.charAt(i);
        }
        String result = word.substring(beginIndex, endIndex);
        return word;
    }

    static String replacingCharacters(char oldCharacter, char newCharacter) {
        String name = "Paavana";
        String word = "";
        for (int i = 0; i < name.length(); i++) {
            if (name.charAt(i) == oldCharacter) {
                word = word + newCharacter;
            } else {
                word = word + name.charAt(i);
            }
        }
        return word;
    }

    /*
     * static int findFirstOccurenceIndex() {
     * String hayStack = "aadbutsad";
     * String needle = "sad";
     * int startIndex = 0;
     * for (int i = 0; i < hayStack.length(); i++) {
     * for (int j = 0; j < needle.length(); j++) {
     * if (hayStack.charAt(j) == needle.charAt(j)) {
     * startIndex = i;
     * 
     * }
     * }
     * }
     * return -1;
     * }
     */
    class Solution {
        public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
            String newWord1 = "";
            String newWord2 = "";
            for (int i = 0; i < word1.length - 1; i++) {
                newWord1 = newWord1 + word1[i];
                newWord2 = newWord2 + word2[i];
            }
            if (newWord1.equals(newWord2)) {
                return true;
            } else {
                return false;
            }
        }
    }

    static void getCountOfFrequentlyRepeated() {
        String word = "banana";
        for (int i = 0; i < word.length(); i++) {
            boolean isFound = false;
            for (int k = 0; k < i; k++) {
                if (word.charAt(i) == word.charAt(k)) {
                    isFound = true;
                    break;
                }
            }
            if (isFound) {
                continue;
            }
            int count = 0;
            for (int j = 0; j < word.length(); j++) {
                if (word.charAt(i) == word.charAt(j)) {
                    count++;
                }

            }
            System.out.println(word.charAt(i) + " = " + count);
        }
    }

    static void getIndexOf() {
        String word = "www.google.com";
        System.out.println(word.lastIndexOf(".", 4));
    }

    static String usingJoinMethod() {
        String word1 = "Good";
        String word2 = "Morning";
        String result = "";
        System.out.println(word1 + " " + word2);

        for (int i = 0; i < word1.length(); i++) {
            result += word1.charAt(i);
        }
        for (int j = 0; j < word2.length(); j++) {
            if (j == 0) {
                result += " ";
            }
            result += word2.charAt(j);
        }
        return result;
    }

    static void print5Times() {
        String word = "Java";
        System.out.println(word.repeat(5));
    }

    static void convertIntegerToString() {
        int[] array = { 1, 2, 3, 4, 5 };
        String word = "";
        String val = "";
        char c = 'A';
        System.out.println(String.valueOf(c));
        for (int i = 0; i < array.length; i++) {
            word = word + array[i];
            val += String.valueOf(array[i]);
        }
        System.out.println(word);
        System.out.println(val);
    }

    static void usingReplaceAll() {
        String word = "Java is easy.Java is powerful.";
        String res = word.replaceFirst("is", "will be");
        System.out.println(res);
    }

    static char findMaximumCharacter() {
        String word = " Paavana";
        char maxchar = '\0';
        int maxCount = Integer.MIN_VALUE;
        for (int i = 0; i < word.length(); i++) {
            boolean isFound = false;
            for (int k = 0; k < i; k++) {
                if (word.charAt(i) == word.charAt(k)) {
                    isFound = true;
                    break;
                }
            }
            if (isFound) {
                continue;
            }
            int count = 0;
            for (int j = 0; j < word.length(); j++) {
                if (word.charAt(i) == word.charAt(j)) {
                    count++;
                }
            }

            int current = count;
            if (current > maxCount) {
                maxCount = count;
                maxchar = word.charAt(i);
            }
        }
        return maxchar;
    }

    static char findMinimumRepeatedCharacter() {
        String word = "Paavana";
        char minCharacter = '\0';
        int mincount = Integer.MAX_VALUE;
        for (int i = 0; i < word.length(); i++) {
            boolean isFound = false;
            for (int k = 0; k < i; k++) {
                if (word.charAt(i) == word.charAt(k)) {
                    isFound = true;
                    break;
                }
            }
            if (isFound) {
                continue;
            }
            int count = 0;
            for (int j = 0; j < word.length(); j++) {
                if (word.charAt(i) == word.charAt(j)) {
                    count++;
                }
            }
            int current = count;
            // For first minimum character
            if (current < mincount) {
                mincount = current;
                minCharacter = word.charAt(i);
            }

            // For last minimum character
            /*
             * if (current <= mincount) {
             * mincount = current;
             * minCharacter = word.charAt(i);
             * }
             */
        }
        return minCharacter;
    }

    static void printDuplicateCharacters() {
        System.out.println("The Duplicate characters are : ");
        String word = "Programming";
        for (int i = 0; i < word.length(); i++) {
            boolean isFound = false;
            for (int k = 0; k < i; k++) {
                if (word.charAt(i) == word.charAt(k)) {
                    isFound = true;
                    break;
                }
            }
            if (isFound) {
                continue;
            }
            char val = '\0';
            for (int j = i + 1; j < word.length(); j++) {
                if (word.charAt(i) == word.charAt(j)) {
                    val = word.charAt(i);
                }
            }
            System.out.println(val);
        }
    }

    static void regularExpression() {
        // 01. \d --> matches one digit
        String a = "8";
        System.out.println(a.matches("\\d"));
        System.out.println("A".matches("\\d"));

        System.out.println();

        // 02. \w --> matches one character
        String b = "a";
        System.out.println(b.matches("\\w"));
        System.out.println("9".matches("\\w"));
        System.out.println("@".matches("\\w"));
        System.out.println("_".matches("\\w"));

        System.out.println();

        // 03. \D --> Non digit matching
        String c = "a";
        System.out.println(c.matches("\\D"));
        System.out.println("8".matches("\\D"));
        System.out.println("@".matches("\\D"));

        System.out.println();

        // 04. \s --> matches one white space characters
        String d = " ";
        System.out.println(d.matches("\\s"));
        System.out.println("/".matches("\\s"));
        System.out.println("a".matches("\\s"));
        System.out.println("3".matches("\\s"));

        System.out.println();

        // 05. \S --> matches non white Space characters
        String e = "a";
        System.out.println(e.matches("\\S"));
        System.out.println(" ".matches("\\S"));
        System.out.println("#".matches("\\S"));

        System.out.println();

        // 06. \W --> matches special character (non word character)
        String f = "_";
        System.out.println(f.matches("\\W"));
        System.out.println(" ".matches("\\W"));
        System.out.println("A".matches("\\W"));
        System.out.println("6".matches("\\W"));
    }

    static void quantifiers() {
        // 01. Star quantifier - 0 or more (tells how many characters to match)
        String s1 = "abcbbaaac";
        String s2 = "";
        String s3 = "abc7";

        System.out.println(s1.matches("[abc]*"));
        System.out.println(s2.matches("[abc]*"));
        System.out.println(s3.matches("[abc]*"));

        System.out.println();

        // 02. plus(+) --> check for one or more
        String s4 = "abc";
        String s5 = "";
        String s6 = "aaabbb";
        System.out.println(s4.matches("[abc]+"));
        System.out.println(s5.matches("[abc]+"));
        System.out.println(s6.matches("[abc]+"));

        System.out.println();

        // 03. n --> exact count({n})
        String s7 = "abc";
        String s8 = "ab";
        String s9 = "abcd";
        System.out.println(s7.matches("[abc]{3}"));
        System.out.println(s8.matches("[abc]{3}"));
        System.out.println(s9.matches("[abc]{3}"));
        System.out.println(s9.matches("[abcd]{4}"));

        System.out.println();

        // 04. min and max --> check within range
        String s10 = "abccba";
        String s11 = "ab";
        String s12 = "abccbaaa";
        System.out.println(s10.matches("[abc]{3,7}"));
        System.out.println(s11.matches("[abc]{3,7}"));
        System.out.println(s12.matches("[abc]{3,7}"));

        System.out.println();

        // 05. Question mark (?) --> check for 0 or 1
        String s13 = "ac";
        String s14 = "abc";
        String s15 = "abbc";
        System.out.println(s13.matches("ab?c"));
        System.out.println(s14.matches("ab?c"));
        System.out.println(s15.matches("ab?c"));
        System.out.println(s15.matches("abb?c"));
        System.out.println(s15.matches("ab?b?c"));
    }

    static void builderAndBufferOfString() {
        // 1) append()
        // adds text at the end
        StringBuilder sb = new StringBuilder("Paavana");
        sb.append(" Gowda");

        System.out.println(sb);

        // 2. insert() --> text at specified index
        sb.insert(1, "b");
        System.out.println(sb);

        // 3. delete() --> deletes char from begin to end -1
        sb.delete(1, 2);
        System.out.println(sb);

        // 4 replace
        sb.replace(0, 7, "Karthik");
        System.out.println(sb);

        // 5. reverse
        System.out.println(sb.reverse());

        // 6. capacity
        System.out.println("The capacity :" + sb.capacity());

        // 7.ensure capacity
        sb.ensureCapacity(50);
        System.out.println("Ensure capacity :" + sb.capacity());

        // 8. setCharAt
        sb.setCharAt(0, 'P');
        System.out.println(sb);

        // 7. setLength
        sb.setLength(7);
        System.out.println(sb);
    }

    // 8. substring()
    // 9. toString()

    // Methods for String Buffer
    // 1. append()
    // 2. reverse()

    // 1. extract user name and domian from you emain id domain- gmail.com and only
    // gmail
    // check domain using equals
    // 2. check whether the given String is hexa decimal or binary (matches)
    // 3. check whether the given string is in date format
    // "01/12/2000"
    // 4. remove all special characters
    // 5. remove extra spaces
    // 6. count words in a String

    static void extractGmail() {
        String email = "paavanavenkatesh1970@gmail.com";
        String word = "";
        String domain = "";
        String justGmail = "";
        int index = 0;
        int dot = 0;
        for (int i = 0; i < email.length(); i++) {
            if (email.charAt(i) == '@') {
                index = i;
                break;
            }
        }
        for (int j = 0; j < index; j++) {
            word += email.charAt(j);
        }
        System.out.println(word);

        for (int k = index + 1; k < email.length(); k++) {
            domain += email.charAt(k);
        }
        System.out.println(domain);

        for (int l = index; l < email.length(); l++) {
            if (email.charAt(l) == '.') {
                dot = l;
                break;
            }
        }
        for (int p = index + 1; p < dot; p++) {
            justGmail += email.charAt(p);
        }
        System.out.println(justGmail);
    }

    static void checkStringisHexaDecimal() {
        String word = "0x2A";
        System.out.println(word.matches("0[xX][a-f0-9A-F]+"));
    }

    static void checkDateFormat() {
        String date = "15/09/2004";
        System.out.println(date.matches("[0-9]{2}/[0-9]{2}/[0-9]{4}"));
    }

    static void removeSpecialCharacters() {
        String word = "Pr@ogr**ammi#ng";
        String sent = word.replaceAll("[^a-zA-Z0-9]", "");
        System.out.println(sent);
    }

    static void removeSpaces() {
        String word = "Hello World";
        String sent = word.replaceAll("[ ]", "");
        System.out.println(sent);
    }

    static int countOfWords() {
        String word = "Java is Easy.";
        int count = 0;
        for (int i = 0; i < word.length(); i++) {
            if ((i == 0 && word.charAt(i) != ' ') || (word.charAt(i) != ' ' && word.charAt(i - 1) == ' ')) {
                count++;
            }
        }
        return count;
    }

    static char printFirstNonRepeatingCharacter() {
        String word = "Programming";
        for (int i = 0; i < word.length(); i++) {
            boolean isFound = false;
            for (int k = 0; k < i; k++) {
                if (word.charAt(i) == word.charAt(k)) {
                    isFound = true;
                    break;
                }
            }
            if (isFound) {
                continue;
            }
            boolean isfound = false;
            for (int j = i + 1; j < word.length(); j++) {
                if (word.charAt(i) == word.charAt(j)) {
                    isfound = true;
                    break;
                }
            }
            if (!isfound) {
                return word.charAt(i);
            }
        }
        return '\0';
    }

    static void reverseVowels() {
        String word = "Programming";
        char[] array = word.toCharArray();
        int leftIndex = 0;
        int rightIndex = array.length - 1;

        boolean isFound = false;
        while (leftIndex <= rightIndex) {
            if ((array[leftIndex] == 'a' || array[leftIndex] == 'e' || array[leftIndex] == 'o'
                    || array[leftIndex] == 'i' || array[leftIndex] == 'u')
                    && (array[rightIndex] == 'a' || array[rightIndex] == 'e' || array[rightIndex] == 'o'
                            || array[rightIndex] == 'i' || array[rightIndex] == 'u')) {
                isFound = true;
                char temp = array[leftIndex];
                array[leftIndex] = array[rightIndex];
                array[rightIndex] = temp;
            }
            if (isFound) {

            }
            leftIndex++;
            rightIndex--;
        }
        String res = new String(array);
        System.out.println(res);
    }

    static void testCasesForPalindrome() {
        String word = "A man, a plan, a canal: Panama";
        boolean isPalindrome = true;

        // 1. convert everything to lowercase
        word = word.toLowerCase();

        // 2. keep only letters and digits
        // ignore : spaces , : . / etc
        String cleaned = "";
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) >= 'a' && word.charAt(i) <= 'z' || word.charAt(i) >= 'A' && word.charAt(i) <= 'Z'
                    || word.charAt(i) >= '0' && word.charAt(i) <= '9') {
                cleaned += word.charAt(i);
            }
        }
        StringBuilder newString = new StringBuilder(cleaned);
        String reversed = newString.reverse().toString();

        System.out.println(cleaned.equals(reversed));
    }

    static boolean isPlaindrome() {
        String s = "A man, a plan, a canal: Panama";
        s = s.toLowerCase();
        String cleaned = "";
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) >= 'a' && s.charAt(i) <= 'z' || s.charAt(i) >= 'A' && s.charAt(i) <= 'Z'
                    || s.charAt(i) >= '0' && s.charAt(i) <= '9') {
                cleaned += s.charAt(i);
            }
        }
        int left = 0;
        int right = s.length() - 1;
        while (left <= right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    static String printingLettersUsingTheirNumbersAside() {
        StringBuilder result = new StringBuilder();
        String word = "a3b2c";
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            int count = 1;
            if (i + 1 < word.length() && Character.isDigit(i + 1)) {
                count = word.charAt(i) - '0';
            }

            for (int j = 0; j < count; j++) {
                result.append(ch);
            }
        }
        return result.toString();
    }

}