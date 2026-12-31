public class QueueMain {
    public static void main(String[] args) {
        Queuearray q = new Queuearray(5);

        System.out.println("-------------------------------");
        System.out.println(" Initially ");
        System.out.println("-------------------------------");

        q.display();

        System.out.println();

        System.out.println("Is Queue Empty ?? --> " + q.isEmpty());

        System.out.println();

        System.out.println("-------------------------------");
        System.out.println("Enqueue Operation.");
        System.out.println("-------------------------------");

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);

        System.out.println();

        q.display();

        System.out.println();

        System.out.println("-------------------------------");
        System.out.println("First Element.");
        System.out.println("-------------------------------");

        System.out.println(q.first());

        System.out.println();

        System.out.println("-------------------------------");
        System.out.println("Last Element.");
        System.out.println("-------------------------------");

        System.out.println(q.last());

        System.out.println();

        System.out.println("-------------------------------");
        System.out.println("Dequeue Operation.");
        System.out.println("-------------------------------");

        System.out.println(q.dequeue());

        System.out.println();

        System.out.println("Is Queue Full ? --> " + q.isFull());

        System.out.println();

        System.out.println("-------------------------------");
        System.out.println("First After Dequeue");
        System.out.println("-------------------------------");

        System.out.println(q.first());

        System.out.println();

        System.out.println("-------------------------------");
        System.out.println("Last After Dequeue");
        System.out.println("-------------------------------");

        System.out.println(q.last());

        System.out.println();

        System.out.println("---------- Delete Remaining ----------");
        System.out.println(q.dequeue());
        System.out.println(q.dequeue());
        System.out.println(q.dequeue());
        System.out.println(q.dequeue());

        System.out.println();

        q.display();

    }
}
