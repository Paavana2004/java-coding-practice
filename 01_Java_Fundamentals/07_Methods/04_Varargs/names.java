public class names {
    public static void main(String[] args) {
        System.out.println("Team Members are :");
        showNames("Paavana", "Manasa", "Pallavi", "Chethana", "Gowthami");
    }

    static void showNames(String... names) {
        for (String x : names) {
            System.out.println(x);

        }
    }
}
