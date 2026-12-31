import java.util.HashMap;

public class AnagramHashMap {
    public static void main(String[] args) {
        String word1 = "listen";
        String word2 = "olivia";

        boolean answer = isAnagram(word1, word2);
        System.out.println("Is Anagram ? --> " + answer);
    }

    static boolean isAnagram(String word1, String word2) {
        boolean isAnagram = true;
        HashMap<Character, Integer> map1 = new HashMap<>();

        for (int i = 0; i < word1.length(); i++) {
            Character ch = word1.charAt(i);
            if (map1.containsKey(ch)) {
                Integer count = map1.get(ch);
                count++;
                map1.put(ch, count);
            } else {
                map1.put(ch, 1);
            }
        }
        for (int i = 0; i < word2.length(); i++) {
            Character ch = word2.charAt(i);
            if (!map1.containsKey(ch)) {
                isAnagram = false;
                break;
            } else {
                Integer count = map1.get(ch);
                count--;
                map1.put(ch, count);
            }
        }

        // Check all the key have 0 count
        for (Character ch : map1.keySet()) {
            Integer count = map1.get(ch);
            if (count != 0) {
                isAnagram = false;
                break;
            }
        }
        return isAnagram;
    }
}
