public class seconds {
    public static void main(String[] args) {
        int seconds_input = 3600;
        int seconds_per_minute = 60;
        int minutes_per_hour = 60;

        System.out.println("===Converting the seconds to hours and minutes===");

        int hour = seconds_input / (seconds_per_minute * minutes_per_hour);
        int minutes = seconds_input / minutes_per_hour;

        System.out.println("3600 seconds is converted into Hour = " + hour + "hr");
        System.out.println("3600 seconds is converted into minutes = " + minutes + "min");

    }
}
