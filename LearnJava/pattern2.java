public class pattern2 {
    public static void main(String[] args) {
        int count = 0;
        for (int i = 1; i <= 5; i++) {
            System.out.println();
            for (int j = 1; j <= 5; j++) {
                count = count + 1;
                // System.out.format("%02d ", count);
                System.out.print(count + " ");
            }
        }
    }
}
