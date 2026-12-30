public class tracepractice1 {
    public static void main(String[] args) {

        for (int i = 1; i <= 3; i++) {

            int j = 1;

            while (j <= 3) {

                if (j == 2) {
                    j++;
                    continue;
                }

                int k = 1;

                do {
                    if (k == 2) {
                        break;
                    }

                    System.out.println(i + " " + j + " " + k);

                    k++;

                } while (k <= 3);

                j++;
            }
        }
    }
}