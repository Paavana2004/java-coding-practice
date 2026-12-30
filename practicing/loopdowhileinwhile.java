public class loopdowhileinwhile {
    public static void main(String[] args) {
        int i = 1;
        do {
            int j = 1;
            while (j <= 5) {
                System.out.print(j + " ");
                j++;
            }
            System.out.println();
            i++;
        } while (i <= 5);
    }
}
