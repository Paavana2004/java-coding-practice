import java.util.Scanner;

public class employeesalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Basic Pay :");
        long basic = sc.nextLong();

        System.out.print("Enter HRA :");
        long hra = sc.nextLong();

        System.out.print("Enter DA :");
        long da = sc.nextLong();
        System.out.println();

        employeesalary grossSalary = new employeesalary();
        long totalSalary = grossSalary.calculateGrossSalary(basic, hra, DA);
        System.out.print("Gross Salary of the employee is :" + totalSalary);
    }

    long calculateGrossSalary(long basic, long hra, long da) {
        return basic + hra + da;
    }
}
