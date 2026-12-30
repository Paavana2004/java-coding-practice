import java.util.Scanner;

public class percentage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of subjects :");
        int n = sc.nextInt();

        int[] marks = new int[n];
        System.out.println("Enter the marks :");

        for (int i = 0; i < marks.length; i++) {
            marks[i] = sc.nextInt();
        }

        int percentageofStudent = percentage(marks);
        System.out.println("The percentage of the student is : " + percentageofStudent);

    }

    static int totalMarks(int marks[]) {
        int total = 0;
        for (int i = 0; i < marks.length; i++) {
            total = total + marks[i];
        }
        return total;
    }

    static int percentage(int marks[]) {
        int overall_Marks = marks.length * 100;
        return (totalMarks(marks) * 100) / overall_Marks;
    }
}
