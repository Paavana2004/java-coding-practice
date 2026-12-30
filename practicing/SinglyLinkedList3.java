public class SinglyLinkedList3 {
    public static void main(String[] args) {
        Node head = null;
        System.out.println("Inserting one Node :");
        head = insertAtStart(100, head);
        printList(head);
        System.out.println();

        System.out.println("Inserting 200 as newNode :");
        head = insertAtStart(200, head);
        printList(head);
        System.out.println();

        System.out.println("Inserting 200 as newNode :");
        head = insertAtStart(300, head);
        printList(head);
        System.out.println();

        head = deleteAtPosition(head, 200);
        printList(head);
        /*
         * System.out.println("Deleting at Start :");
         * head = deleteAtStart(head);
         * printList(head);
         */

        /*
         * System.out.println("Deleting At End :");
         * head = deleteAtEnd(head);
         * printList(head);
         */

    }

    static Node insertAtStart(int value, Node head) {
        Node newNode = new Node();
        newNode.data = value;
        newNode.next = null;

        if (head != null) { // list alli ondh aadru node irlebeku i mean list empty illa andre matra ee line
                            // execute agodhu
            newNode.next = head; // illi head hatra ondh address iruthe aa address na naanu newNode alli iro next

            // alli store madthivi because we don't want to override.
        }
        return newNode; // newNode alli iro address na head ge return madthini because prathi sala hosa
                        // node insert aadha haage aa starting alli insert agiro node ne head madbeku
                        // adhakke
    }

    static Node deleteAtStart(Node head) {
        if (head == null) {
            return null;
        }
        return head.next;
    }

    static Node deleteAtEnd(Node head) {
        if (head == null || head.next == null) { // list empty iddaga and and head.next null ge point agiruthe so naanu
                                                 // null ne return maadthini
            return null;

        }
        Node lastSecondNode = head; // lastNode hindhe ninthu naavu lastnode na cyt maadbeku
        while (lastSecondNode.next.next != null) { // namge lastNode gothilla so yellivargu node null ge point agirodh
                                                   // sigalvo allivargu loop run madu
            lastSecondNode = lastSecondNode.next; // lastSecondNode ge lastNode dhu address copy madthini
        }
        lastSecondNode.next = null; // lastSecondNode alli copy agiro lastNode address na null indha override
                                    // madthini
        return head; // head yake return madthini andre , illi head change agthilla
    }

    static Node deleteAtPosition(Node head, int key) {
        if (head == null) {
            return null;
        }
        if (head.data == key) {
            return head.next;
        } else if (head.next == null) {
            return head;
        }
        Node keyNode = head.next;

        Node previousNode = head;

        while (keyNode != null) {
            if (keyNode.data == key) {
                break;
            }
            previousNode = keyNode;
            keyNode = keyNode.next;
        }
        if (keyNode != null && keyNode.data == key) {
            previousNode.next = keyNode.next;
        }
        return head;
    }

    static void printList(Node head) {
        System.out.print("head -> ");
        Node currentHead = head;
        while (currentHead != null) { // last node null iruthe alva so allivargu yella node alli iro data na print
                                      // madu antha
            System.out.print(currentHead.data + " -> ");
            currentHead = currentHead.next;
        }
        System.out.print("null");
    }
}