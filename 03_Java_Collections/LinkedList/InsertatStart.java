public class InsertatStart {
    public static void main(String[] args) {
        Insert head = null;
        head = insertatStart(20, head);
        head = insertatStart(10, head);
        head = insertatStart(5, head);
        printElements(head);
    }

    static Insert insertatStart(int data, Insert head) {
        Insert newNode = new Insert();
        newNode.data = data;
        newNode.next = null;

        if (head == null) {
            return newNode;
        }
        Insert currentHead = head;
        newNode.next = currentHead;
        return newNode;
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
