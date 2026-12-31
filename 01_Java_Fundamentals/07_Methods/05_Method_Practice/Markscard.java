import java.util.*;

public class Markscard {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your Name : ");
        String name = sc.next();
        System.out.println();

        System.out.print("Enter your Register Number :");
        String regNo = sc.next();
        System.out.println();

        System.out.print("Enter the Marks :");
        int subject1 = sc.nextInt();
        int subject2 = sc.nextInt();
        int subject3 = sc.nextInt();
        System.out.println();

        int result1 = calculateTotalMarks(subject1, subject2, subject3);
        System.out.print("The Total Marks :" + result1);

        double result2 = calculatePercentage(subject1, subject2, subject3);
        System.out.print("The Percentage :" + result2);

        char result3 = getStudentGrade(subject1, subject2, subject3);
        System.out.print("The Grade : " + result3);

    }

    // tO calculate totalmarks
    static int calculateTotalMarks(int subject1, int subject2, int subject3) {
        return subject1 + subject2 + subject3;
    }

    // to calculate percentage
    static double calculatePercentage(int number1, int number2, int number3) {
        int totalOfallSubject = 300;
        return calculateTotalMarks(number1, number2, number3) * 100 / totalOfallSubject;
    }

    // to check the grade
    static char getStudentGrade(int subject1, int subject2, int subject3) {
        if (calculateTotalMarks(subject1, subject2, subject3) <= 300
                && calculateTotalMarks(subject1, subject2, subject3) >= 250) {
            return 'A';
        } else if (calculateTotalMarks(subject1, subject2, subject3) <= 249
                && calculateTotalMarks(subject1, subject2, subject3) >= 200) {
            return 'B';

        } else if (calculateTotalMarks(subject1, subject2, subject3) <= 199
                && calculateTotalMarks(subject1, subject2, subject3) >= 150) {
            return 'C';
        } else {
            return 'D';
        }
    }
}