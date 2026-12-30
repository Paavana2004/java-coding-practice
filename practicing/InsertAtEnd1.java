public class InsertAtEnd1 {
    public static void main(String[] args) {
        Insert head = null;
        head = insertAtEnd(head, 10);
        head = insertAtEnd(head, 20);
        head = insertAtEnd(head, 30);
        head = insertAtEnd(head, 40);
        printElements(head);
        System.out.println();

        /*
         * head = insertAtPosition(head, 45, 40);
         * printElements(head);
         */
        /*
         * head = deleteAtStart(head);
         * printElements(head);
         * 
         * System.out.println();
         * 
         * head = deleteAtEnd(head);
         * printElements(head);
         */

        head = deleteAtPosition(head, 30);
        printElements(head);
    }

    static Insert insertAtEnd(Insert head, int data) {
        Insert newNode = new Insert();
        newNode.data = data;
        newNode.next = null;

        if (head == null) {
            return newNode;
        }
        Insert currentHead = head;
        while (currentHead.next != null) {
            currentHead = currentHead.next;
        }
        currentHead.next = newNode;
        return head;
    }

    static Insert insertAtPosition(Insert head, int data, int key) {
        Insert newNode = new Insert();
        newNode.data = data;
        newNode.next = null;

        Insert keyNode = head;
        while (keyNode != null) {
            if (keyNode.data == key) {
                newNode.next = keyNode.next;
                keyNode.next = newNode;
            }
            keyNode = keyNode.next;
        }
        return head;
    }

    static Insert deleteAtStart(Insert head) {
        if (head == null) {
            return head;
        }
        head = head.next;
        return head;
    }

    static Insert deleteAtEnd(Insert head) {
        if (head == null || head.next == null) {
            return head;
        }
        Insert lastSecondNode = head;
        while (lastSecondNode.next.next != null) {
            lastSecondNode = lastSecondNode.next;
        }
        lastSecondNode.next = null;
        return head;
    }

    static Insert deleteAtPosition(Insert head, int key) {
        if (head == null) {
            return head;
        }
        Insert keyNode = head;
        if (keyNode.data == key) {
            return head;
        }

        Insert currentHead = head;
        while (currentHead.next != null) {
            if (currentHead.next.data == key) {
                currentHead.next = currentHead.next.next;
                return head;
            }
            currentHead = currentHead.next;
        }
        return head;
    }

    static void printElements(Insert head) {
        System.out.print("head -> ");
        Insert temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.print("null");
    }
}
