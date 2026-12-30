public class InsertatEnd {
    public static void main(String[] args) {
        Node head = null;
        printlist(head);
        System.out.println();

        head = insertAtEnd(100, head);
        printlist(head);
        System.out.println();

        head = insertAtEnd(200, head);
        printlist(head);
        System.out.println( );

        insertAfterPosition(head, 100, 150);
        printlist(head);

    }
    static Node insertAtEnd(int data , Node head){
        Node lastNode = new Node();
        lastNode.data = data;
        lastNode.next = null;

        if(head == null){
            return lastNode;
        }

        Node currentLastNode = head;
        while (currentLastNode.next != null){
            currentLastNode = currentLastNode.next; // yaake andre nange jump agbeku ondh node indha innondh node ge 
        }
        currentLastNode.next = lastNode;
        return head;
    }
    static  void printlist(Node head){
        Node temp = head;
        System.out.print("head -> ");
        while(temp != null){
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.print("null");
    }

    static  void insertAfterPosition(Node head , int key , int data){
        Node newNode = new Node();
        newNode.data = data;
        newNode.next = null;

        if(head == null){
            return ;
        }

        Node keyNode = head;
        while(keyNode != null && keyNode.data != key){
            keyNode = keyNode.next;
        }
        if(keyNode == null){
            return;
        }

        newNode.next = keyNode.next;
        keyNode.next = newNode;
        
    }
}
