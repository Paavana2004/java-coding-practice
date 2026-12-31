public class InsertingInLinkedList {
    public static void main(String[] args) {
        Node08 head = null;

        head = insertAtStart(10, head);
        head = insertAtStart(5, head);
        head = insertAtEnd(head, 20);

        head = insetAtPosition(head, 17, 3);
        /*
         * head = deleteAtStart(head);
         * head = deleteAtEnd(head);
         */
        head = deleteAtPosition(head, 2);
        printElements(head);
    }

    static Node08 insertAtStart(int data, Node08 head) {
        Node08 newNode = new Node08();
        newNode.data = data;
        newNode.next = null;

        if (head == null) {
            return newNode;
        }
        newNode.next = head;
        return newNode;
    }

    static Node08 insertAtEnd(Node08 head, int data) {
        Node08 newNode = new Node08();
        newNode.data = data;
        newNode.next = null;
        if (head == null) {
            return newNode;
        }

        Node08 currentHead = head;
        while (currentHead.next != null) {
            currentHead = currentHead.next;
        }
        currentHead.next = newNode;
        return head;
    }

    static Node08 insetAtPosition(Node08 head, int data, int position) {
        Node08 newNode = new Node08();
        newNode.data = data;
        newNode.next = null;
        if (head == null) {
            return newNode;
        }
        Node08 current = head;
        int count = 1;
        while (current.next != null) {
            current = current.next;
            count++;
        }
        if (position < 1 || position > count + 1) {
            return head;
        }
        if (position == 1) {
            newNode.next = head;
            return newNode;
        }
        Node08 currentHead = head;
        int currentPosition = 1;
        while (currentPosition < position - 1) {
            currentHead = currentHead.next;
            currentPosition++;
        }
        newNode.next = currentHead.next;
        currentHead.next = newNode;
        return head;
    }

    static Node08 deleteAtStart(Node08 head) {
        if (head == null) {
            return head;
        }
        head = head.next;
        return head;
    }

    static Node08 deleteAtEnd(Node08 head) {
        if (head == null) {
            return head;
        }
        if (head.next == null) {
            return null;
        }
        Node08 currentHead = head;
        while (currentHead.next.next != null) {
            currentHead = currentHead.next;
        }
        currentHead.next = null;
        return head;
    }

    static Node08 deleteAtPosition(Node08 head, int position) {
        if (head == null || position < 1) {
            return head;
        }
        if (position == 1) {
            return head.next;
        }
        Node08 currentHead = head;
        int currentPosition = 1;
        while (currentPosition < position - 1 && currentHead.next != null) {
            currentHead = currentHead.next;
            currentPosition++;
        }
        currentHead.next = currentHead.next.next;
        return head;
    }

    static void printElements(Node08 head) {
        System.out.print("head -> ");
        Node08 current = head;
        while (current != null) {
            System.out.print(current.data + " --> ");
            current = current.next;
        }
        System.out.print("null");
    }
}
