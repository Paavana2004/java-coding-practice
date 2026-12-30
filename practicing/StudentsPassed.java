public class StudentsPassed {
    public static void main(String[] args) {
        int array[] = { 40, 22, 35, 90, 18 };
        int result = getCountofStudentsPassed(array);
        System.out.println(result);
    }

    static int getCountofStudentsPassed(int array[]) {
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] >= 35) {
                count++;
            }
        }
        return count;
    }
}
