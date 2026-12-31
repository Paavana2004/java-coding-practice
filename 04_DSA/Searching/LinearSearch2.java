public class LinearSearch2 {
    public static void main(String[] args) {
        int array[] = { 10, 20, 40, 50 };
        boolean value = searchAnElementfromList(array, 30);
        System.out.println(value);
    }

    static boolean searchAnElementfromList(int array[], int key) {
        if (array == null || array.length == 0) {
            return false;
        }
        for (int i = 0; i < array.length; i++) {
            if (array[i] == key) {
                return true;
            }
        }
        return false;
    }
}
