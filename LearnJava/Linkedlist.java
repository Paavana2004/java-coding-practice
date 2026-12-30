public class Linkedlist {
    public static void main(String[] args) {
        Node firstNode = new Node();
        Node secondNode = new Node();
        Node thirdNode = new Node();
        Node newNode = new Node();

        firstNode.data = 1;
        firstNode.next = secondNode;
        Node head = firstNode;
        secondNode.data = 2;
        secondNode.next = thirdNode;

        thirdNode.data = 3;
        thirdNode.next = null;

        newNode.data = 0;
        newNode.next = null;

        newNode.next = head;
        head = newNode.next;

        System.out.println();
    }
}
