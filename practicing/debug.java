public class debug {

    public static void main(String[] args) {

        int total = 0;

        for (int i = 1; i <= 4; i++) {

            System.out.println("Outer i = " + i);

            int j = 1;

            while (j <= 4) {

                if (j == 2) {
                    j++;
                    continue;
                }

                if (i == 3 && j == 3) {
                    break;
                }

                int k = 1;

                do {

                    if (k == 2) {
                        k++;
                        continue;
                    }

                    total = total + i + j + k;

                    System.out.println(
                            "i = " + i +
                                    ", j = " + j +
                                    ", k = " + k +
                                    ", total = " + total);

                    k++;

                } while (k <= 3);

                j++;
            }

            System.out.println("End of outer iteration");
        }

        System.out.println("Final total = " + total);
    }
}
