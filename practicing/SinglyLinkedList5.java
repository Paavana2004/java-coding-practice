public class SinglyLinkedList5 {
    public static void main(String[] args) {
        Node head = null;
        head = indextAtStart(100, head);
        printList(head);

        System.out.println();

        head = indextAtStart(200, head);
        printList(head);

        System.out.println();

        head = indextAtStart(300, head);
        printList(head);
    }

    static Node indextAtStart(int data, Node head) {
        Node newNode = new Node();
        newNode.data = data;
        newNode.next = null;

        /*
         * if (head == null) {
         * head.next = newNode; // This wont work beacuse head is not original it is
         * duplicate
         * }
         */
        Node currenthead = head;
        if (currenthead != null) {
            newNode.next = currenthead;

        }
        return newNode;
    }

    static void printList(Node head) {
        System.out.print("head -> ");
        Node currentNode = head;
        while (currentNode != null) {
            System.out.print(currentNode.data + " -> ");
            currentNode = currentNode.next;
        }
        System.out.print("null");
    }
}