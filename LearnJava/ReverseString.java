import java.util.Arrays;

public class ReverseString {
    public static void main(String[] args) {
        String[] s = { "h", "e", "l", "l", "o" };
        char[] str = new char[s.length];
        for (int i = 0; i < s.length; i++) {
            str[i] = s[i].charAt(0);
        }
        char[] result = stringProblem(str);
        System.out.println(Arrays.toString(result));
    }

    static char[] stringProblem(char[] s) {
        int index = 0;
        for (int i = s.length - 1; i > 0; i--) {
            char temp = s[index];
            s[index] = s[i];
            s[i] = temp;
            index++;
        }
        return s;
    }
}
