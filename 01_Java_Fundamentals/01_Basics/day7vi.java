public class day7vi {
    public static void main(String[] args) {
        // SYNTAX ERROR
        int a = 10;
        System.out.println(a);

        // LOGICAL ERROR
        int length = 20;
        int breadth = 30;
        int area = length * breadth;
        System.out.println(area);

        // TYPE MISMATCH ERROR
        double b = 10.5;
        int c = (int) b;

        // WRONG METHOD
        System.out.println(area);

        // RETURNTYPE MISMATCH ERROR AND BRACKET ERROR

        System.out.println(add());

        // DUPLICATING VARIABLE
        int age1 = 25;
        int age2 = 25;
        System.out.println(age1);
        System.out.println(age2);

        // VARIABLE DOES NOT GIVE DEFAULT VALUES UNTIL IT IS INITIALIZED WITH OBJECT
        // int age;
        // System.out.println(age);// here we have create static object before main
        // method

    }

    static int add() {
        return 4;
    }
}
