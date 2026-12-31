public class loopwhileindowhile {
    public static void main(String[] args) {
        int i = 1;
        while (i <= 5) {
            int j = 1;
            do {
                System.out.print(j + " ");
                j++;
            } while (j <= 5);
            System.out.println();
            i++;
        }
    }
}
