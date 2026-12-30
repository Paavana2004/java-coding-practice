import java.util.Arrays;

public class Train {
    public static void main(String[] args) {
        int[] arrivalTime = { 900, 940, 950, 1100, 1500, 1800, 930, 1000, 1200, 1600 };
        int[] departureTime = { 910, 1200, 1120, 1130, 1900, 2000, 1100, 1030, 1300, 1700 };

        int numberOfPlatforms = getMinimumNumberOfPlatforms(arrivalTime, departureTime);
        System.out.println("The minimum Number Of Platforms required : " + numberOfPlatforms);
    }

    static int getMinimumNumberOfPlatforms(int[] arrivalTime, int[] departureTime) {
        if (arrivalTime == null || departureTime == null || arrivalTime.length != departureTime.length) {
            return -1;
        }
        int maxSofar = 0;
        int arrivalIndex = 0;
        int departureIndex = 0;
        Arrays.sort(arrivalTime);
        System.out.println("After Sorting arrival time :" + Arrays.toString(arrivalTime));

        System.out.println();

        Arrays.sort(departureTime);
        System.out.println("after sorting departure time :" + Arrays.toString(departureTime));
        int currentCount = 0;
        while (arrivalIndex < arrivalTime.length) {
            if (arrivalTime[arrivalIndex] < departureTime[departureIndex]) {
                currentCount++;
                if (maxSofar < currentCount) {
                    maxSofar = currentCount;
                }
                arrivalIndex++;
            } else {
                if (currentCount == 0) {
                    return -1;
                }
                currentCount--;
                departureIndex++;
            }

        }
        return maxSofar;
    }
}
