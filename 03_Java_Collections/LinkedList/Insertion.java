public class Insertion {
    public static void main(String[] args) {
        Node head = null;
        printList(head);
        System.out.println();

        // Function invocation
        head = insertAtStart(100, head);
        printList(head);
        System.out.println();

        head = insertAtStart(200, head);
        printList(head);
        System.out.println();

        head = insertAtStart(300, head);
        printList(head);
    }

    // node - because we have to return address
    // Function definition
    static Node insertAtStart(int value, Node currenthead) {
        // Creation of a newNode and set the values
        Node newNode = new Node();
        newNode.data = value;
        newNode.next = null;

        // Test case 1 head is null or list is empty
        /*
         * if (currenthead == null) {
         * return newNode;
         * } else {// Test case 2 - list is not empty or there are no more nodes
         * newNode.next = currenthead;
         * return newNode;
         * }
         */
        if (currenthead != null) {
            newNode.next = currenthead;
        }
        return newNode;
    }

    static void printList(Node head) {
        System.out.print("head -> ");
        Node monkey = head;

        while (monkey != null) {
            System.out.print(monkey.data + " -> ");
            monkey = monkey.next;
        }

        System.out.print("null");
    }
}