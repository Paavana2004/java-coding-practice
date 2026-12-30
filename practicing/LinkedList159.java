public class LinkedList159 {
    public static void main(String[] args) {
        Node15 head = null;
        Node15 List2head = null;
        head = insertNodeAtEnd(head, 1);
        head = insertNodeAtEnd(head, 2);
        head = insertNodeAtEnd(head, 2);
        head = insertNodeAtEnd(head, 3);

        head = insertNodeAtEnd(head, 3);
        printElements(head);
        System.out.println();

        List2head = insertNodeAtEnd1(List2head, 4);
        List2head = insertNodeAtEnd1(List2head, 5);
        List2head = insertNodeAtEnd1(List2head, 6);
        printElements(List2head);

        int count = getCountOfNodes(head);
        System.out.println("Number Of Nodes :" + count);

        int sum = getSumOfNodes(head);
        System.out.println("Sum Of Nodes :" + sum);

        int largest = getLargestValue(head);
        System.out.println("Largest Node :" + largest);

        int countOfEven = getCountOfEven(head);
        System.out.println("Count Of Even Number :" + countOfEven);

        boolean result = isTargetFound(head, 65);
        System.out.println("Is Target Found :" + result);

        double average = calculateAverage(head);
        System.out.println("Average Of Nodes :" + average);

        /*
         * head = insertAtEnd(head, 4);
         * printElements(head);
         * System.out.println();
         */

        /*
         * head = insertAtStart(head, 1);
         * head = insertAtStart(head, 2);
         * printElements(head);
         * System.out.println();
         */

        int stopNumber = getStopNumberMostPassengerBoarded(head);
        System.out.println("Stop Number :" + stopNumber);

        int countOfCoaches = getCountOfCoachesOverCrowded(head);
        System.out.println("Number Of Coaches OverCrowded : " + countOfCoaches);

        int positionOfGivenValue = getPositionOfGivenValue(head, 3);
        System.out.println("Position of Given Value: " + positionOfGivenValue);

        /*
         * head = deleteRepeatedNode(head, 7);
         * printElements(head);
         */

        /*
         * head = replaceNegativewithZero(head);
         * printElements(head);
         */
        System.out.println();

        /*
         * Node15 List3head = null;
         * List3head = sumOfNodes(head, List2head, List3head);
         * System.out.print("Sum Of each Node : ");
         * printElements(List3head);
         */

        System.out.println();

        boolean result15 = isListSame(head, List2head);
        System.out.println("Is List same ? -> " + result15);

        /*
         * head = connectTwolinkedLists(head, List2head);
         * printElements(head);
         */

        System.out.println();

        /*
         * int middleNode = getTheSecondMiddleNode(head);
         * System.out.println("The middleNode Of the List is : " + middleNode);
         */

        head = removeDuplicates(head);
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

    static Node15 insertNodeAtEnd1(Node15 head, int data) {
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

    static void printElements(Node15 head) {
        Node15 temp = head;
        System.out.print("head -> ");
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.print(" null ");
    }

    // -----------------Program 1--------------------
    static int getCountOfNodes(Node15 head) {
        if (head == null) {
            return 0;
        }
        int count = 0;
        while (head != null) {
            count++;
            head = head.next;
        }
        return count;
    }

    // ----------------------Program 2--------------------------
    static int getSumOfNodes(Node15 head) {
        if (head == null) {
            return 0;
        }
        int sum = 0;
        while (head != null) {
            sum = sum + head.data;
            head = head.next;
        }
        return sum;
    }

    // ------------------Program 3-----------------------
    static int getLargestValue(Node15 head) {
        if (head == null) {
            return 0;
        }
        int largest = head.data;
        while (head != null) {
            if (head.data > largest) {
                largest = head.data;
            }
            head = head.next;
        }
        return largest;
    }

    // ---------------------Program 4----------------------------
    static int getCountOfEven(Node15 head) {
        if (head == null) {
            return 0;
        }
        int countOfEven = 0;
        while (head != null) {
            if (head.data % 2 == 0) {
                countOfEven++;
            }
            head = head.next;
        }
        return countOfEven;
    }

    // ----------------------Program 5------------------------
    static boolean isTargetFound(Node15 head, int target) {
        if (head != null) {
            return false;
        }
        while (head != null) {
            if (head.data == target) {
                return true;
            }
            head = head.next;
        }
        return false;
    }

    // ------------------Program 6-----------------------
    static double calculateAverage(Node15 head) {
        if (head == null) {
            return 0.0;
        }
        double count = 1;
        double sum = 0;
        double average = 0;
        while (head != null) {
            sum = sum + head.data;
            count++;
            head = head.next;
        }
        average = sum / count;
        return average;
    }

    // ----------------------Program 7--------------------------
    static Node15 insertAtEnd(Node15 head, int value) {
        if (head == null) {
            return null;
        }
        Node15 newNode = new Node15();
        newNode.data = value;
        newNode.next = null;
        Node15 currentHead = head;
        while (currentHead.next != null) {
            currentHead = currentHead.next;
        }
        currentHead.next = newNode;
        return head;
    }

    // -----------------Program 8-----------------------
    static Node15 insertAtStart(Node15 head, int value) {
        if (head == null) {
            return null;
        }
        Node15 newNode = new Node15();
        newNode.data = value;
        newNode.next = head;
        return newNode;
    }

    // ------------------Program 9----------------------------
    static int getStopNumberMostPassengerBoarded(Node15 head) {
        if (head == null) {
            return 0;
        }
        int numberOfPassengersBoarded = head.data;
        int stopNumber = 1;
        while (head != null) {
            if (head.data > numberOfPassengersBoarded) {
                numberOfPassengersBoarded = head.data;
                stopNumber++;
            }
            head = head.next;
        }
        return stopNumber;
    }

    // -----------------Program 10---------------------------
    static int getCountOfCoachesOverCrowded(Node15 head) {
        if (head == null) {
            return 0;
        }
        int countOfCoaches = 0;
        while (head != null) {
            if (head.data >= 80) {
                countOfCoaches++;
            }
            head = head.next;
        }
        return countOfCoaches;
    }

    // ----------------------Program 11------------------------
    static int getPositionOfGivenValue(Node15 head, int target) {
        if (head == null) {
            return 0;
        }
        int position = 1;
        while (head != null) {
            if (head.data == target) {
                position++;
                return position;
            }
            head = head.next;
        }
        return -1;
    }

    // -----------------Program 12------------------------
    static Node15 deleteRepeatedNode(Node15 head, int target) {
        if (head == null) {
            return null;
        }
        if (head.data == target) {
            head = head.next;
        }
        Node15 fast = head;
        Node15 slow = head;
        while (fast != null && slow != null) {
            if (fast.data == target) {
                slow.next = fast.next;

            } else {
                fast = fast.next;
            }
        }
        return head;
    }

    // -------------------Program 13-------------------
    static Node15 replaceNegativewithZero(Node15 head) {
        Node15 currentNode = head;
        while (currentNode != null) {
            if (currentNode.data < 0) {
                currentNode.data = 0;
            }
            currentNode = currentNode.next;
        }
        return head;
    }

    // ---------------------Program 14----------------------
    static Node15 sumOfNodes(Node15 List1head, Node15 List2head, Node15 List3head) {
        if (List1head == null && List2head == null) {
            return List3head;
        }

        Node15 firstHead = List1head;
        Node15 secondHead = List2head;
        while (firstHead != null && secondHead != null) {
            int sum = firstHead.data + secondHead.data;

            Node15 newNode = new Node15();
            newNode.data = sum;
            newNode.next = null;

            if (List3head == null) {
                List3head = newNode;
            } else {
                Node15 currentHead = List3head;
                while (currentHead.next != null) {
                    currentHead = currentHead.next;
                }
                currentHead.next = newNode;
            }
            firstHead = firstHead.next;
            secondHead = secondHead.next;
        }
        return List3head;
    }

    // --------------------Program 15----------------------------------------
    static boolean isListSame(Node15 list1head, Node15 list2head) {
        Node15 firstHead = list1head;
        Node15 secondHead = list2head;
        while (firstHead != null && secondHead != null) {
            if (firstHead.data != secondHead.data) {
                return false;
            }
            firstHead = firstHead.next;
            secondHead = secondHead.next;
        }
        return true;
    }

    // -------------------Program 16---------------------------------------
    static Node15 connectTwolinkedLists(Node15 head, Node15 list2Head) {
        Node15 firstHead = head;
        while (firstHead.next != null) {
            firstHead = firstHead.next;
        }
        firstHead.next = list2Head;
        return head;
    }

    // -------------------Program 19----------------------------------
    static int getTheSecondMiddleNode(Node15 head) {
        if (head == null) {
            return -1;
        }
        int totalNodes = 1;
        Node15 currhead = head;
        while (currhead != null) {
            currhead = currhead.next;
            totalNodes++;
        }
        int middleNode = (totalNodes / 2) + 1;
        int value = 0;
        Node15 currentHead = head;
        int position = 1;
        while (position <= middleNode) {
            value = currentHead.data;
            currentHead = currentHead.next;
            position++;
        }
        return value;
    }

    // ----------------------------Program 23----------------------------
    static Node15 removeDuplicates(Node15 head) {
        if (head == null) {
            return null;
        }
        Node15 currentHead = head;
        while (currentHead != null & currentHead.next != null) {
            if (currentHead.data == currentHead.next.data) {
                currentHead.next = currentHead.next.next;
            } else {
                currentHead = currentHead.next;
            }
        }
        return head;
    }
}
