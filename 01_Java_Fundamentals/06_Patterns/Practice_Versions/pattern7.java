public class pattern7 {
    public static void main(String[] args) {
        for (int row = 1; row <= 5; row++) {
            for (int space = 4; space >= row; space--) {
                System.out.print("  ");
            }
            for (int star = 1; star < row;) {
                star = star + 2;
                System.out.print(" *");
            }
            System.out.println();
        }
    }
}
