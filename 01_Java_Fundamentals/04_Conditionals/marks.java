import java.util.Scanner;

public class marks {
    public static void main(String[] args) {
        int marks;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the marks :");
        marks = sc.nextInt();

        boolean passed_exam;
        System.out.println("Enter that you have passed the exam or not :");
        passed_exam = sc.nextBoolean();

        if ((marks >= 85) && (passed_exam == true)) {
            System.out.println("You will get the admission.");
        } else {
            System.out.println("You have failed the exams no admission.");
        }
    }
}
