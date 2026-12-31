public class TrainPlatformProblem {
    public static void main(String[] args) {

        int[] arrival = { 1000, 1020, 930 };
        int[] departure = { 1015, 1030, 1100 };

        int platforms = 0;
        int maxPlatforms = 0;

        for (int i = 0; i < arrival.length; i++) {

            platforms = 0;

            for (int j = 0; j < arrival.length; j++) {

                if (arrival[i] >= arrival[j] &&
                        arrival[i] < departure[j]) {

                    platforms++;
                }
            }

            if (platforms > maxPlatforms) {
                maxPlatforms = platforms;
            }
        }

        System.out.println("Minimum platforms required: " + maxPlatforms);
    }

}

