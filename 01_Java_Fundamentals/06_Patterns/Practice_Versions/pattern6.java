public class pattern6 {
    public static void main(String[] args) {

        for (int row = 1; row <= 5; row++) {

            for (int star = 1; star <= 5; star++) {
                if (star <= row) {
                    System.out.print("* ");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        for (int row = 1; row <= 5; row++) {
            if (row == 1) {
                continue;
            }
            for (int star = 5; star >= 1; star--) {
                if (star >= row) {
                    System.out.print("* ");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
