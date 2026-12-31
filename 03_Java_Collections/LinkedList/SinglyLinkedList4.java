public class SinglyLinkedList4 {
    public static void main(String[] args) {
        Node head = null;

        head = insertAtStart(100, head);
        printLinkedList(head);

        System.out.println();

        head = insertAtStart(200, head);
        printLinkedList(head);
    }

    static Node insertAtStart(int data, Node head) {
        Node newNode = new Node();
        newNode.data = data;
        newNode.next = null;

        if (head != null) {
            newNode.next = head;
        }
        return newNode;
    }

    static void printLinkedList(Node head) {
        Node currentHead = head;
        System.out.print("head -> ");
        while (currentHead != null) {
            System.out.print(currentHead.data + " -> ");
            currentHead = currentHead.next;
        }
        System.out.print("null");
    }
}
