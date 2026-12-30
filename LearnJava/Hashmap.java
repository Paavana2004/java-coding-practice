import java.util.*;

public class Hashmap {
    public static void main(String[] args) {
        /*
         * inserting();
         * /*
         * boolean ans = inserting();
         * System.out.println(ans);
         */
        /*
         * String[] words = { "abc", "car", "ada", "racecar", "cool" };
         * String ans = firstPalindrome(words);
         * System.out.println(ans);
         */

        int[] nums = { 10, 12, 11, 9, 6, 19, 11 };
        int value = frequency(nums);
        System.out.println(value);

        int[] salary = { 1000, 2000, 3000 };
        double avg = average(salary);
        System.out.println(avg);
        /*
         * String word = "Paavana";
         * frequencyOfString(word);
         */

        /*
         * String sentence = "java is easy and java is good";
         * frequencyOfWords(sentence);
         * 
         * int number = 122345221;
         * frequencyOfNumber(number);
         * 
         * String word1 = "Beautiful";
         * frequencyOfVowels(word1);
         * 
         * frequencyOfConsonants(word1);
         * 
         * int nums[] = { 15 };
         * int value = maxFrequencyElements(nums);
         * System.out.println(value);
         */
    }

    static void inserting() {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Apple", 1);
        map.put("Banana", 2);
        map.put("Mango", 3);
        map.put("Apple", 5);

        int val = map.get("Apple");
        map.put("Apple", val + 1);

        map.put("Apple", val - 1);

        val = map.get("Apple");

        map.put("Apple", val + 1);
        map.remove("Apple");
        // return map.containsKey("Apple");
        System.out.println(map.keySet());
        System.out.println(map.values());
        // System.out.println(map.get("Apple"));

    }

    static String firstPalindrome(String[] words) {
        String word = "";
        for (int i = 0; i < words.length; i++) {
            word = words[i];
            int left = 0;
            int right = word.length() - 1;
            while (left <= right) {
                if (word.charAt(left) != word.charAt(right)) {
                    break;
                }
                left++;
                right--;
                if (left > right) {
                    return word;
                }
            }
        }
        return "";
    }

    static int frequency(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int key : nums) {
            if (map.containsKey(key)) {
                map.put(key, map.get(key) + 1);
            } else {
                map.put(key, 1);
            }
        }
        int max = 0;
        int sum = 0;
        for (int key : map.keySet()) {
            if (map.get(key) > max) {
                max = map.get(key);
            }
        }
        for (int key : map.keySet()) {
            if (map.get(key) == max) {
                sum = sum + map.get(key);
            }
        }
        return sum;
    }

    static void frequencyOfString(String word) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1);
            } else {
                map.put(ch, 1);
            }
        }
        System.out.println(map);
    }

    static void frequencyOfWords(String sentence) {
        HashMap<String, Integer> map = new HashMap<>();
        String[] word = sentence.split(" ");
        System.out.println(Arrays.toString(word));
        for (int i = 0; i < word.length; i++) {
            if (map.containsKey(word[i])) {
                map.put(word[i], map.get(word[i]) + 1);
            } else {
                map.put(word[i], 1);
            }
        }
        System.out.println(map);
    }

    static void frequencyOfNumber(int number) {
        HashMap<Integer, Integer> map = new HashMap<>();
        while (number > 0) {
            int digit = number % 10;
            if (map.containsKey(digit)) {
                map.put(digit, map.get(digit) + 1);
            } else {
                map.put(digit, 1);
            }
            number = number / 10;
        }
        System.out.println(map);
    }

    static void frequencyOfVowels(String word) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                if (map.containsKey(ch)) {
                    map.put(ch, map.get(ch) + 1);
                } else {
                    map.put(ch, 1);
                }
            }
        }
        System.out.println(map);
    }

    static void frequencyOfConsonants(String word) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if (ch != 'a' && ch != 'e' && ch != 'i' && ch != 'o' && ch != 'u') {
                if (map.containsKey(ch)) {
                    map.put(ch, map.get(ch) + 1);
                } else {
                    map.put(ch, 1);
                }
            }
        }
        System.out.println(map);
    }

    static int maxFrequencyElements(int[] nums) {
        int frequency[] = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            int index = nums[i];
            frequency[index]++;
        }
        int sum = 0;
        int max = 0;
        for (int i = 0; i < frequency.length; i++) {
            if (max <= frequency[i]) {
                max = frequency[i];
                sum = sum + max;
            }

        }
        return sum;
    }

    static double average(int[] salary) {
        double max = Double.MIN_VALUE;
        double min = Double.MAX_VALUE;
        double sum = 0;
        double avg = 0;
        for (int i = 0; i < salary.length; i++) {
            if (max < salary[i]) {
                max = salary[i];
            }
        }
        for (int i = 0; i < salary.length; i++) {
            if (min > salary[i]) {
                min = salary[i];
            }
        }
        int count = 0;
        for (int i = 0; i < salary.length; i++) {
            if (salary[i] != max && salary[i] != min) {
                sum += salary[i];
                count++;
            }
        }
        avg = sum / count;
        return avg;
    }
}
