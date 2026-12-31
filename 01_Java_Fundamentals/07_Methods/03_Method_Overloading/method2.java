public class method2 {
    public static void main(String[] args) {
        String name = "Paavana";
        String time = "Morning";

        greet();
        System.out.println();

        greet(name);
        System.out.println();

        greet(name, time);
        System.out.println();
    }

    static void greet() {
        System.out.println("Hello");
    }

    static void greet(String name) {
        System.out.println("Hello " + name);
    }

    static void greet(String name, String time) {
        System.out.println("Good " + time + " " + name);
    }
}
