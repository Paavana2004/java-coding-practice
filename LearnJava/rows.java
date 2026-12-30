public class rows {
    public static void main(String[] args) {
        int total_number_people = 125;
        int seats_per_row = 12;

        int complete_rows = total_number_people / seats_per_row;
        int people_seated_last = total_number_people % seats_per_row;

        System.out.println(complete_rows + " rows are completely filled.");
        System.out.println("People seated at the last row are " + people_seated_last);
    }
}
