public class ArrayDemo {
    public static void main(String[] args) {
        MyArray myarray = new MyArray();// Object Created

        myarray.insertAtEnd(10);
        myarray.insertAtEnd(20);
        myarray.insertAtEnd(30);
        myarray.insertAtEnd(40);
        myarray.insertAtEnd(50);

        // System.out.println("After Inserting 10 and 20 at end : ");
        myarray.printElements();

        /*
         * myarray.insertAtStart(5);
         * System.out.println("After inserting 5 at Start :");
         * myarray.printElements();
         * 
         * myarray.insertAtPosition(2, 15);
         * System.out.println("After inserting at position :");
         * myarray.printElements();
         * 
         * myarray.insertAtEnd(40);
         * System.out.println("After Inserting 10 and 20 at end : ");
         * myarray.printElements();
         */
        /*
         * System.out.println("Deleting From End :");
         * myarray.deleteFromEnd();
         * myarray.printElements();
         */
        /*
         * System.out.println("Deleting from Start :");
         * myarray.deleteFromStart();
         * myarray.printElements();
         */

        System.out.println("Deleting At any Position :");
        myarray.deleteFromAnyPosition(2);
        myarray.printElements();
    }
}
