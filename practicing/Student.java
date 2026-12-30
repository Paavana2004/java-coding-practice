import java.util.Scanner;

public class Student {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your name :");
        String name = sc.next();

        System.out.println("Enter the number of subjects :");
        int n = sc.nextInt();

        int[] marks = new int[n];
        System.out.println("Enter the marks :");

        for (int i = 0; i < n; i++) {
            marks[i] = sc.nextInt();
        }

        int total_marks = totalMarks(marks);
        System.out.println("Total Marks :" + total_marks);

        int percentage = percentage(marks);
        System.out.println("Percentage of marks :" + percentage);

        char grade = grade(percentage);
        System.out.println("Grade of the student :" + grade);

    }

    static int totalMarks(int marks[]) {
        int total_marks = 0;
        for (int i = 0; i < marks.length; i++) {
            total_marks = total_marks + marks[i];

        }
        return total_marks;
    }

    static int percentage(int marks[]) {
        int total_mark_subjects = marks.length * 100;
        return totalMarks(marks) * 100 / total_mark_subjects;
    }

    static char grade(int percentage) {
        if (percentage >= 85) {
            return 'A';
        } else if (percentage >= 65) {
            return 'B';

        } else if (percentage >= 40) {
            return 'C';
        } else {
            return 'D';
        }
    }
}
