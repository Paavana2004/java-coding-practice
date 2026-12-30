public class break2 {
    public static void main(String[] args) {
        // for (char ch = 'A'; ch <= 'Z'; ch++) {
        // if (ch == 'M') {
        // break;
        // }
        // System.out.println(ch);
        // }
        char ch = 'A';
        do {
            if (ch == 'M') {
                break;
            }
            System.out.println(ch);
            ch++;
        } while (ch <= 'Z');
    }
}
