public class sentence {
    public static void main(String[] args) {
        // Scenario-1 Both string literals
        String S1 = "Saturday";
        String S2 = "Saturday";

        if (S1 == S2) {
            System.out.println("Equal");// Output is equal because the S1 and S2 is having the same content so memory
                                        // says when the content is repeating why would i create another memory space i
                                        // will store it one
        } else {
            System.out.println("Not Equal");
        }

        // When Both variables have different content
        String S3 = "Saturday";
        String S4 = "Sunday";

        if (S3 == S4) {
            System.out.println("Equal");

        } else {
            System.out.println("Not equal");// Output is not equal because the content of the string is different which
                                            // have different address
        }

        // Scenario-3 while creating the object
        String S5 = new String("Saturday");
        String S6 = new String("Saturday");
        if (S5 == S6) {
            System.out.println("Equal");
        } else {
            System.out.println("Not Equal");// here not equal beacuse S1 and S2 are different objects which have
                                            // different addresses
        }

        // Scenario-4 which have different content and also include the object

        String S7 = "Java";
        String S8 = new String("Java");

        if (S7 == S8) {
            System.out.println("Equal");
        } else {
            System.out.println("Not Equal");// because here s1 value is in stack but s8 value is in heap because it
                                            // creates object in heap

        }
    }
}
