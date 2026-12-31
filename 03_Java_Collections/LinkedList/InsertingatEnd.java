public class InsertingatEnd {
    public static void main(String[] args) {
        Node firstNode = new Node();
        firstNode.data = 1;
        firstNode.next = null;

        Node secondNode = new Node();
        secondNode.data = 2;
        secondNode.next = null;

        firstNode.next = secondNode;

        Node thirdNode = new Node();
        thirdNode.data = 3;
        thirdNode.next = null;

        secondNode.next = thirdNode;

        Node lastNode = new Node();
        lastNode.data = 4;
        lastNode.next = null;

        thirdNode.next = lastNode;

        Node head = firstNode;
        System.out.print("head -> ");
        Node current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.print(" -> null");
    }
}
