public class divisible {
    public static void main(String[] args) {
        int array[] = { 15, 9, 30, 10, 45, 7 };
        int result = getcountofnumbersDivisible(array);
        System.out.println(result);
    }

    static int getcountofnumbersDivisible(int array[]) {
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] % 3 == 0 || array[i] % 5 == 0) {
                count++;
            }
        }
        return count;
    }

}
