public class InsertinginArray {
    public static void main(String[] args) {
        InsertingDemo insert = new InsertingDemo();

        insert.insertAtEnd(5);
        insert.insertAtEnd(10);
        insert.insertAtEnd(20);
        insert.insertAtEnd(25);

        insert.printElements();
        System.out.println();

        /*
         * insert.insertAtStart(1);
         * insert.printElements();
         * System.out.println();
         */
        insert.insertAtPosition(2, 15);
        insert.printElements();

    }
}