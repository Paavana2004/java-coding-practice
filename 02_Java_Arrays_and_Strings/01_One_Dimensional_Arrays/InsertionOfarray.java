public class InsertionOfarray {
    public static void main(String[] args) {
        MyArray1 myArray = new MyArray1();
        myArray.insertAtEnd(10);
        myArray.insertAtEnd(20);

        myArray.insertAtStart(5);

        myArray.insertAtPosition(25, 2);
        myArray.insertAtPosition(30, 3);
        // myArray.insertAtEnd(100);
        /*
         * myArray.deletAtEnd();
         * myArray.deletAtEnd();
         * myArray.deletAtStart();
         * myArray.deletAtStart();
         * myArray.deletAtStart();
         */
        /*
         * myArray.deletePosition(3);
         * myArray.deletePosition(2);
         * myArray.deletePosition(3);
         */
        myArray.printElements();
    }
}
