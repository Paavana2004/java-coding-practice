import java.util.Arrays;

public class Anagram {
    public static void main(String[] args) {
        String s = "silent";
        String t = "listen";

        boolean answer2 = anagramApproach2(s, t);
        System.out.println(answer2);

        int train = findMinimumPlatforms();
        System.out.println(train);
    }

    static boolean anagramApproach2(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int frequency[] = new int[26];
        for (int i = 0; i < s.length(); i++) {
            int index = s.charAt(i) - 'a';
            frequency[index]++;
        }
        for (int i = 0; i < t.length(); i++) {
            int index = t.charAt(i) - 'a';
            frequency[index]--;
        }
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] != 0) {
                return false;
            }
        }
        return true;
    }

    static int findMinimumPlatforms() {
        int[] arrival = { 900, 940, 950, 1100, 1500, 1800 };
        int[] departure = { 910, 1200, 1120, 1130, 1900, 2000 };
        Arrays.sort(arrival);
        Arrays.sort(departure);

        int minimumPlatform = 0;
        int currentCount = 0;
        int arrivalIndex = 0;
        int departureIndex = 0;
        while (arrivalIndex < arrival.length) {
            if (arrival[arrivalIndex] <= departure[departureIndex]) {
                currentCount++;
                if (minimumPlatform < currentCount) {
                    minimumPlatform = currentCount;
                }
                arrivalIndex++;
            } else if (arrival[arrivalIndex] > departure[departureIndex]) {
                if (currentCount == 0) {
                    return -1;
                }
                currentCount--;
                departureIndex++;
            }
        }
        return minimumPlatform;
    }
}