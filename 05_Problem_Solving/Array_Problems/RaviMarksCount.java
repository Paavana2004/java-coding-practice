public class RaviMarksCount {
    public static void main(String[] args) {
        int ravi[] = { 78, 65, 90, 55, 82 };
        int sita[] = { 70, 80, 85, 60, 82 };
        int result = getCountofSubjectsRaviScoredMorethanSita(ravi, sita);
        System.out.println(result);
    }

    static int getCountofSubjectsRaviScoredMorethanSita(int ravi[], int sita[]) {
        int count = 0;
        for (int i = 0; i < ravi.length; i++) {
            if (ravi[i] > sita[i]) {
                count++;
            }
        }
        return count;
    }
}
