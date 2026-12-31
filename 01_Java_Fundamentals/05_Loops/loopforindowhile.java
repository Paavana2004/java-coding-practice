public class loopforindowhile {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            System.out.println();
            int j = 1;
            do {
                System.out.print(j + " ");
                j++;
            } while (j <= 5);
        }
    }
}