public class GradesOfaClass {
    public static void main(String[] args) {
        char array[] = { 'A', 'B', 'A', 'C', 'A', 'B' };
        int result = getCountOfStudentsWhoGotA(array);
        System.out.println(result);
    }

    static int getCountOfStudentsWhoGotA(char[] array) {
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == 'A') {
                count++;
            }
        }
        return count;
    }
}
