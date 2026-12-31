public class display {
    public static void main(String[] args) {

        int number = 12;
        String name = "Paavana";
        double number1 = 456.89;
        int age = 23;

        display d = new display();
        int roolno = d.display(number);
        System.out.println(roolno);

        String yourname = d.display(name);
        System.out.println(yourname);

        double salary = d.display(number1);
        System.out.println(salary);

        String nameandage = d.display(yourname, age);
        System.out.println(nameandage);
    }

    int display(int number) {
        return number;
    }

    String display(String name) {
        return name;
    }

    double display(double number1) {
        return number1;
    }

    String display(String name, int age) {
        return name + age;
    }
}
