public class Player {
    public static void main(String[] args) {
        int player1[] = { 30, 45, 20 };
        int player2[] = { 50, 10, 40 };
        int player3[] = { 25, 35, 30 };

        int result = getThehighestScoredPlayer(player1, player2, player3);
        System.out.println(result);
    }

    static int getThehighestScoredPlayer(int[] player1, int player2[], int player3[]) {
        int sum1 = 0;
        int sum2 = 0;
        int sum3 = 0;

        for (int i = 0; i < player1.length; i++) {
            sum1 = sum1 + player1[i];
        }
        for (int j = 0; j < player2.length; j++) {
            sum2 = sum2 + player2[j];
        }
        for (int k = 0; k < player3.length; k++) {
            sum3 = sum3 + player3[k];
        }

        if (sum1 > sum2 && sum1 > sum3) {
            return 1;
        } else if (sum2 > sum1 && sum2 > sum3) {
            return 2;
        } else {
            return 3;
        }

    }
}
