public class Studentsmarks {
    public static void main(String[] args) {
        int array[] = { 40, 22, 35, 90, 18 };
        int result = countOfStudentsPassed(array);
        System.out.println(result);
    }

    static int countOfStudentsPassed(int array[]) {
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] >= 35) {
                count++;
            }
        }
        return count;
    }
}
