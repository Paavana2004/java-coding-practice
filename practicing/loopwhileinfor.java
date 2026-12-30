public class loopwhileinfor {
    public static void main(String[] args) {
        int i = 1;
        while (i <= 5) {
            for (int j = 1; j <= 5; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
            i++;
        }
    }
}
