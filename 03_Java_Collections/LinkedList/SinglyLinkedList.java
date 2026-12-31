public class SinglyLinkedList {
    public static void main(String[] args) {
        // Created a new Node
        Node newNode = new Node();
        Node secondNode = new Node();

        newNode.data = 101;
        newNode.next = secondNode;

        secondNode.data = 102;
        secondNode.next = null;
        System.out.println("First Node :");
        System.out.println(newNode.toString());
        System.out.println(newNode.data);
        System.out.println(newNode.next);
        System.out.println();

        System.out.println("Second Node :");
        System.out.println(secondNode.toString());
        System.out.println(secondNode.data);
        System.out.println(secondNode.next);

        //System.out.println(newNode.next.next.next);
        //System.out.println(newNode.next.next.next.next);
    }
}
