public class break1 {
    public static void main(String[] args) {
        // for (int index = 1; index <= 10; index++) {
        // if (index == 5) {
        // break;
        // }
        // System.out.println(index);
        // }
        int index = 1;
        do {
            if (index == 5) {
                break;
            }
            System.out.println(index);
            index++;
        } while (index <= 10);
    }
}
