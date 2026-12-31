import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class CommonFriends {
    public static void main(String[] args) {
        ArrayList<String> batch1 = new ArrayList<>();
        batch1.add("Paavana");
        batch1.add("Vindhya");
        batch1.add("Mansa");
        batch1.add("Pradnya");
        batch1.add("Pradnya");

        ArrayList<String> batch2 = new ArrayList<>();
        batch2.add("Tiger");
        batch2.add("Pradnya");
        batch2.add("Mansa");
        batch2.add("Rabbit");

        ArrayList<String> students = getCommonStudents(batch1, batch2);
        System.out.println(students);

        ArrayList<String> students1 = getCommonStudentsFast(batch1, batch2);
        System.out.println(students1);

        ArrayList<String> students2 = getCommonStudentsFastV2(batch1, batch2);
        System.out.println(students2);
    }

    public static ArrayList<String> getCommonStudents(ArrayList<String> list1, ArrayList<String> list2) {
        ArrayList<String> commonFriends = new ArrayList<>();
        for (String nameList1 : list1) {
            if (list2.contains(nameList1)) {
                commonFriends.add(nameList1);
            }
        }
        return commonFriends;
    }

    public static ArrayList<String> getCommonStudentsFast(ArrayList<String> list1, ArrayList<String> list2) {
        ArrayList<String> commonFriends = new ArrayList<>();
        HashSet<String> commonList1NameSet = new HashSet<>();

        for (String nameList1 : list1) {
            commonList1NameSet.add(nameList1.toLowerCase());
        }
        System.out.println("List 1 name ");
        System.out.println(commonList1NameSet);

        for (String nameList2 : list2) {
            if (commonList1NameSet.contains(nameList2.toLowerCase())) {
                commonFriends.add(nameList2);
            }
        }
        return commonFriends;
    }

    public static ArrayList<String> getCommonStudentsFastV2(ArrayList<String> list1, ArrayList<String> list2) {
        ArrayList<String> commonFriends = new ArrayList<>();
        HashMap<String, Integer> listNameHashMap = new HashMap<>();
        for (String list1Name : list1) {
            listNameHashMap.put(list1Name.toLowerCase(), 1);
        }
        for (String list2Name : list2) {
            if (listNameHashMap.containsKey(list2Name.toLowerCase())) {
                commonFriends.add(list2Name);
            }
        }
        return commonFriends;
    }
}
