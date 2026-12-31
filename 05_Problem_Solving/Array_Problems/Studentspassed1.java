import java.util.Scanner;

public class Studentspassed1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of an Array :");
        int n = sc.nextInt();

        System.out.print("Enter the " + n + " Elements of an array :");
        int studentsMarks[] = new int[n];
        for (int i = 0; i < n; i++) {
            studentsMarks[i] = sc.nextInt();
        }

        int result = getTheCountofStudentsPassed(studentsMarks);
        System.out.println(result);
    }

    static int getTheCountofStudentsPassed(int studentsMarks[]) {
        if (studentsMarks == null || studentsMarks.length == 0) {
            return -1;
        }
        int count = 0;
        for (int i = 0; i < studentsMarks.length; i++) {
            if (studentsMarks[i] >= 35) {
                count++;
            }
        }
        return count;
    }
}
