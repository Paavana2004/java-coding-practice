public class Singlylinkedlist2 {
    public static void main(String[] args) {
        Node head = null;
        head = insertNodeAtStart(100, head);
        printLinkedList(head);
        System.out.println();

        head = insertNodeAtStart(200, head);
        printLinkedList(head);
        System.out.println();

        head = insertNodeAtStart(300, head);
        printLinkedList(head);

    }

    static Node insertNodeAtStart(int passingValue, Node head) {
        Node newNode = new Node();
        newNode.data = passingValue;
        newNode.next = head;

        head = newNode;
        return head;
    }

    static  Node 

    static void printLinkedList(Node head) {
        System.out.print("head -> ");
        Node currenthead = head;
        while (currenthead != null) {
            System.out.print(currenthead.data + " -> ");
            currenthead = currenthead.next;
        }
        System.out.print("null");
    }
}
