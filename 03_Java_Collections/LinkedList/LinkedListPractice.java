public class LinkedList {
    public static void main(String[] args) {
        Node secondNode = new Node();
        secondNode.data = 2;
        secondNode.next = null;

        Node thirdNode = new Node();
        thirdNode.data = 3;
        thirdNode.next = null;

        // illi second node ge third node dhu reference kodthidini
        secondNode.next = thirdNode;

        Node fourthNode = new Node();
        fourthNode.data = 4;
        fourthNode.next = null;

        // illi naanu third node ge fourth node dhu reference pass madthidini
        thirdNode.next = fourthNode;

        Node firstNode = new Node();
        firstNode.data = 1;

        Node head = secondNode;
        firstNode.next = head;

        head = firstNode;

        Node current = head;
        System.out.print("head -> ");

        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
    }
}
