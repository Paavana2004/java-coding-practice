import java.util.Arrays;

public class MaxCountOfWorld {
    static int mostWordsFound(String[] sentences) {
        int maxCount = 0;
        for (int i = 0; i < sentences.length; i++) {
            int currentCount = 1;
            for (int j = 0; j < sentences[i].length(); j++) {
                if (sentences[i].charAt(j) == ' ') {
                    currentCount++;
                }
            }
            if (maxCount < currentCount) {
                maxCount = currentCount;
            }
        }
        return maxCount;
    }

    static boolean uniqueOccurrences(int[] arr) {
        int frequency[] = new int[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            int index = Math.abs(arr[i]);
            frequency[index]++;
        }
        System.out.println(Arrays.toString(frequency));
        for (int j = 0; j < frequency.length - 1; j++) {
            if (frequency[j] == frequency[j + 1] && frequency[j] > 0 && frequency[j + 1] > 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String[] array = { "alice and bob love leetcode", "i think so too", "this is great thanks very much" };
        int maxCount = mostWordsFound(array);
        System.out.println(maxCount);

        int arr[] = { 4, 0, 2, -5, -4 };
        boolean answer = uniqueOccurrences(arr);
        System.out.println(answer);
    }
}
