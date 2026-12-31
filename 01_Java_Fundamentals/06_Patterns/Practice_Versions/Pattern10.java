public class Pattern10 {
    public static void main(String[] args) {
        for (int row = 1; row <= 5; row++) { // Outer Loop
            for (int space = 4; space >= row; space--) {
                System.out.print(" ");
            }
            for (int star = 1; star <= row; star++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
