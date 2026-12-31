public class function {

    static void calculateSalary() {
        calculateTax();
    }

    static void calculateTax() {
        calculateDA();
        System.out.println("Tax Done.");

    }

    static void calculateDA() {
        calculateHRA();
        System.out.println("DA done");
    }

    static void calculateHRA() {
        calculateBasicPay();
        System.out.println("HRA done.");
    }

    static void calculateBasicPay() {
        System.out.println("Basic Pay Done.");
    }

    public static void main(String[] args) {
        calculateSalary();
        System.out.println("Salary Done.");
    }
}
