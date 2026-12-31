public class Pattern12 {
    public static void main(String[] args) {
        for (int row = 1; row <= 4; row++) {
            for (int space = 0; space <= row; space++) {
                System.out.print("  ");
            }
            for (int star = 1; star <= 9 - 2 * row; star++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
