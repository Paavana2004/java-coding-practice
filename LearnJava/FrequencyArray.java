public class FrequencyArray {
    public static void main(String[] args) {
        String s = "ababcc";

        boolean answer = areOccurrencesEqual(s);
        System.out.println(answer);
    }

    static boolean areOccurrencesEqual(String s) {
        int frequency[] = new int[26];
        int index = 0;
        s.to
        for (int i = 0; i < s.length(); i++) {
            index = s.charAt(i) - 'a';
            frequency[index]++;
        }
        int value = frequency[index];
        for (int j = 0; j < s.length(); j++) {
            index = s.charAt(j) - 'a';
            if (frequency[index] != value) {
                return false;
            }
        }
        return true;
    }
}