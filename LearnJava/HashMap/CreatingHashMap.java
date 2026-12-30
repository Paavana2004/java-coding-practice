package HashMap;

import java.util.HashMap;

public class CreatingHashMap {
    public static void main(String[] args) {
        HashMap<Integer, String> name = new HashMap<>();

        // Inserting into HashMap
        name.put(1, "Paavana");
        name.put(2, "Sanketh");
        name.put(3, "Vindhya");

        // Update
        name.put(1, "Mahesh Arali");

        // Search
        Integer isStudentPresent = 2;
        if (name.containsKey(isStudentPresent)) {
            System.out.println("student Present " + isStudentPresent);
        } else {
            System.out.println("student is not present " + isStudentPresent);
        }

        // removing
        name.remove(isStudentPresent);

        Integer isStudentRemoved = 2;
        if (name.containsKey(isStudentRemoved)) {
            System.out.println("Not removed.");
        } else {
            System.out.println("removed");
        }
    }
}
