public class LinkedList5 {
    public static void main(String[] args) {
        Node1 head = null;
        printElements(head);

        System.out.println();

        head = insertAtEndinaList(head, 10);
        head = insertAtEndinaList(head, 20);
        head = insertAtEndinaList(head, 20);
        head = insertAtEndinaList(head, 40);
        head = insertAtEndinaList(head, 50);
        head = insertAtEndinaList(head, 60);
        head = insertAtEndinaList(head, 60);
        head = insertAtEndinaList(head, 80);
        printElements(head);
        System.out.println();
        int result = getValueOfMiddleOne(head);
        System.out.println(result);

        int result1 = get5thevenNumber(head);
        System.out.println(result1);

        int reverse = getReverseDecimalValueOfList(head);
        System.out.println(reverse);

        head = removeDuplicates(head);
        printElements(head);

    }

    static Node1 insertAtEndinaList(Node1 head, int data) {
        Node1 lastNode = new Node1();
        lastNode.data = data;
        lastNode.next = null;

        if (head == null) {
            return lastNode;
        }
        Node1 currentHead = head;
        while (currentHead.next != null) {
            currentHead = currentHead.next;
        }
        currentHead.next = lastNode;
        return head;
    }

    static int getValueOfMiddleOne(Node1 head) {
        int value = 0;
        int count = 1;
        Node1 temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        int middle = count / 2;
        if (middle % 2 != 0) {
            middle = middle + 1;
        }
        Node1 currentHead = head;
        int position = 1;
        while (position <= middle) {
            value = currentHead.data;
            currentHead = currentHead.next;
            position++;
        }
        return value;
    }

    static int get5thevenNumber(Node1 head) {
        if (head == null) {
            return 0;
        }
        int count = 0;
        int value = 0;
        Node1 currentHead = head;
        while (currentHead != null) {
            if (currentHead.data % 2 == 0) {
                count++;
            }
            if (count == 5) {
                value = currentHead.data;
                return value;
            }
            currentHead = currentHead.next;
        }
        return -1;
    }

    static boolean isTwoLinkedListsAreofSameValuesInOrder(Node1 List1Head, Node1 List2Head) {
        Node1 currentHead1 = List1Head;
        Node1 currentHead2 = List2Head;
        while (currentHead1 != null && currentHead2 != null) {
            if (currentHead1.data != currentHead2.data) {
                return false;
            }
            currentHead1 = currentHead1.next;
            currentHead2 = currentHead2.next;
        }
        return true;
    }

    static int getReverseDecimalValueOfList(Node1 head) {
        if (head == null) {
            return 0;
        }
        int number = 0;
        int reverse = 0;
        Node1 currentHead = head;
        while (currentHead != null) {
            number = number * 10 + currentHead.data;
            currentHead = currentHead.next;
        }
        while (number > 0) {
            int digit = number % 10;
            reverse = reverse * 10 + digit;
            number = number / 10;
        }
        return reverse;
    }

    static Node1 removeDuplicates(Node1 head) {
        Node1 currentHead = head;
        while (currentHead.next != null) {
            if (currentHead.data == currentHead.next.data) {
                currentHead.next = currentHead.next.next;
            }
            currentHead = currentHead.next;
        }
        return head;
    }

    static void printElements(Node1 head) {
        System.out.print("head --> ");
        Node1 currentNode = head;
        while (currentNode != null) {
            System.out.print(currentNode.data + " --> ");
            currentNode = currentNode.next;
        }
        System.out.print("null");
    }
}
