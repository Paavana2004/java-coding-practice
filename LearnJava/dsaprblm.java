public class dsaprblm {
    public static void main(String[] args) {

        int[] numbers = { 10, 25, 7, 40, 15 };

        int largest = 0;

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] > largest) {
                largest = numbers[i];
            }
        }

        System.out.println("Largest number: " + largest);
    }
}