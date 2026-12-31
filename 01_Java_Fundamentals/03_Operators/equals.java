public class equals {
    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 10;
        // == works for primitive datatypes
        // .equals works while invoking object
        if (num1 == num2) {
            System.out.println("True");
        } else {
            System.out.println("False");
        }
        // Works for classes , String is a class , that class has object where object
        // has methods
        String day = "Saturday";
        if (day.equals("day")) {
            System.out.println("Holiday.");
        } else {
            System.out.println("Working Day.");
        }
    }

}
