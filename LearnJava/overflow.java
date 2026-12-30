public class overflow {

    static void display() {
        System.out.println("Hello");
        display(); // method calls itself again
    }

    public static void main(String[] args) {
        display();
    }
}
