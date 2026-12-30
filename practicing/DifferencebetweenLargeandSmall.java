public class DifferencebetweenLargeandSmall {
    public static void main(String[] args) {
        int array[] = { 14, 3, 27, 9 };
        int result = diferenceBetweenLargestandSmallest(array);
        System.out.println(result);
    }

    static int diferenceBetweenLargestandSmallest(int array[]) {
        int largest = array[0];
        int smallest = array[0];

        for (int i = 0; i < array.length; i++) {
            if (array[i] > largest) {
                largest = array[i];
            } else if (array[i] < smallest) {
                smallest = array[i];
            }
        }
        int difference = largest - smallest;
        return difference;
    }
}