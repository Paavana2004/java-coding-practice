public class CompareMarks {
    public static void main(String[] args) {
        int ravi[] = { 78, 65, 90, 55, 82 };
        int sita[] = { 70, 80, 85, 60, 82 };
        int result = compareTwoStudentMarks(ravi, sita);
        System.out.println(result);
    }

    static int compareTwoStudentMarks(int ravi[], int sita[]) {
        int count = 0;
        for (int i = 0; i < sita.length; i++) {
            if (ravi[i] > sita[i]) {
                count++;
            }
        }
        return count;
    }
}
