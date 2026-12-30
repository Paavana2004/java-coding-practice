public class LinkedList6 {
    public static void main(String[] args) {
        Node1 head = null;
        printElements(head);

        System.out.println();

        head = insertAtStart(head, 5);
        head = insertAtStart(head, 10);
        printElements(head);
    }

    static Node1 insertAtStart(Node1 head, int data) {
        Node1 newNode = new Node1();
        newNode.data = data;
        newNode.next = null;
        newNode.next = head;
        return newNode;
    }

    static void printElements(Node1 head) {
        System.out.print("head -> ");
        Node1 temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.print("null");
    }
}
