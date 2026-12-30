import java.util.Arrays;

public class Lessandgreat {
    public static void main(String[] args) {
        int[] array = { 45, 67, 100, 52, 99, 120, 50 };

        Lessandgreat obj = new Lessandgreat();
        int[] result = obj.getGreaterthanfifty(array);
        System.out.println(Arrays.toString(result));
    }

    public int[] getGreaterthanfifty(int[] array) {
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] >= 50 && array[i] <= 100)
                count++;

        }
        System.out.println(count);
        int index = 0;
        int arr[] = new int[count];

        for (int i = 0; i < array.length; i++) {
            if (array[i] >= 50 && array[i] <= 100)
                arr[index] = array[i];
            index++;
        }
        return arr;
    }
}
