public class LinkedList15 {
    public static void main(String[] args) {
        Node15 head = null;
        head = insertAtStart(head, 5);
        head = insertAtStart(head, 3);
        head = insertNodeAtEnd(head, 10);
        head = insertNodeAtEnd(head, 20);
        head = insertNodeAtEnd(head, 30);
        printElements(head);

        System.out.println();
        head = insertAtPosition(head, 4, 17);
        printElements(head);

        System.out.println();
        head = deleteAtStart(head);
        printElements(head);

        System.out.println();
        head = deleteAtEnd(head);
        printElements(head);

        System.out.println();
        head = deleteAtPosition(head, 2);
        printElements(head);
    }

    static Node15 insertNodeAtEnd(Node15 head, int data) {
        Node15 newNode = new Node15();
        newNode.data = data;
        newNode.next = null;
        if (head == null) {
            return newNode;
        }

        Node15 currentHead = head;
        while (currentHead.next != null) {
            currentHead = currentHead.next;
        }
        currentHead.next = newNode;
        return head;
    }

    static Node15 insertAtStart(Node15 head, int data) {
        Node15 newNode = new Node15();
        newNode.data = data;
        newNode.next = null;

        if (head == null) {
            return newNode;
        }
        newNode.next = head;
        return newNode;
    }

    static Node15 insertAtPosition(Node15 head, int position, int data) {
        Node15 newnode = new Node15();
        newnode.data = data;
        newnode.next = null;

        if (position < 1) {
            return head;
        }
        if (position == 1) {
            newnode.next = head;
            return newnode;
        }
        if (head == null) {
            return head;
        }
        Node15 currentHead = head;
        int count = 1;
        while (count < position - 1 && currentHead.next != null) {
            currentHead = currentHead.next;
            count++;
        }
        if (count != position - 1) {
            return head;
        }
        newnode.next = currentHead.next;
        currentHead.next = newnode;
        return head;
    }

    static Node15 deleteAtStart(Node15 head) {
        if (head == null) {
            return head;
        }
        head = head.next;
        return head;
    }

    static Node15 deleteAtEnd(Node15 head) {
        if (head == null) {
            return head;
        }
        Node15 currentHead = head;
        while (currentHead.next.next != null) {
            currentHead = currentHead.next;
        }
        currentHead.next = null;
        return head;
    }

    static Node15 deleteAtPosition(Node15 head, int position) {
        if (position < 1 && head == null) {
            return head;
        }
        if (position == 1) {
            head = head.next;
            return head;
        }

        Node15 currenthead = head;
        int count = 1;
        while (count < position - 1 && currenthead.next != null) {
            currenthead = currenthead.next;
            count++;
        }
        if (currenthead.next == null) {
            return head;
        } 
        currenthead.next = currenthead.next.next;
        return head;
    }

    static void printElements(Node15 head) {
        Node15 temp = head;
        System.out.print("head -> ");
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.print(" null ");
    }
}
