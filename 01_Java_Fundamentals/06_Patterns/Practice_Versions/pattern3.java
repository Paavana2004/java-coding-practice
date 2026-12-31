public class pattern3 {
    public static void main(String[] args) {
        for (int rows = 1; rows <= 5; rows++) {
            for (int space = 0; space < rows - 1; space++) {
                System.out.print(" ");
            }
            for (int star = 5; star >= rows; star--) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
