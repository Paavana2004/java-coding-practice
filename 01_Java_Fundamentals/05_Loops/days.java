import java.util.Scanner;

public class days {
    public static void main(String[] args) {
        /*
         * Scanner sc = new Scanner(System.in);
         * System.out.println("Enter the month :");
         * int nameofmonth = sc.nextInt();
         */

        for (int month = 1; month <= 12; month++) {
            System.out.println();
            int dayinMonth = 1;
            if (month == 1) {
                System.out.println("JANUARY");
                dayinMonth = 31;
            } else if (month == 2) {
                System.out.println("FEBRUARY");
                dayinMonth = 28;
            } else if (month == 3) {
                System.out.println("MARCH");
                dayinMonth = 31;
            } else if (month == 4) {
                System.out.println("APRIL");
                dayinMonth = 30;
            } else if (month == 5) {
                System.out.println("MAY");
                dayinMonth = 31;
            } else if (month == 6) {
                System.out.println("JUNE");
                dayinMonth = 30;
            } else if (month == 7) {
                System.out.println("JULY");
                dayinMonth = 31;
            } else if (month == 8) {
                System.out.println("AUGUST");
                dayinMonth = 31;
            } else if (month == 9) {
                System.out.println("SEPTEMBER");
                dayinMonth = 30;
            } else if (month == 10) {
                System.out.println("OCTOBER");
                dayinMonth = 31;
            } else if (month == 11) {
                System.out.println("NOVEMBER");
                dayinMonth = 30;
            } else if (month == 12) {
                System.out.println("DECEMBER");
                dayinMonth = 31;
            }

            for (int days = 1; days <= dayinMonth; days++) {
                System.out.print(days + "  ");
                if (days % 7 == 0) {
                    System.out.println();
                }
            }
            System.out.println();

        }
    }
}
