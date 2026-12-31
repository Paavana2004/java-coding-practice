public class nested {
    public static void main(String[] args) {
        for (int index = 1; index <= 3; index++) {
            System.out.println();
            for (int value = 1; value <= 3; value++) {
                System.out.print("(" + index + "," + value + ") ");
            }
        }
    }
}
