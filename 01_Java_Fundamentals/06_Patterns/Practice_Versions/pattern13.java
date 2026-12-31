public class pattern13 {
    public static void main(String[] args) {
        for (int row = 1; row <= 4; row++) {

            for (int space = 4; space >= row; space--) {
                System.out.print("  ");
            }
            for (int star = 1; star <= 2 * row - 1; star++) {
                System.out.print("* ");
            }

            System.out.println();
        }
        for (int row = 1; row <= 4; row++) {
            for (int space = 0; space <= row; space++) {
                System.out.print("  ");
            }
            for (int star = 1; star <= 7 - 2 * row; star++) {
                System.out.print("* ");
            }
            System.out.println();
        }

    }
}
