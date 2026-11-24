public class QueueMain {

    public static void main(String[] args) {
        System.out.println("Q1: Enqueue");
        q1();

        System.out.println("\nQ2: Dequeue");
        q2();

        System.out.println("\nQ3: Front element");
        q3();

        System.out.println("\nQ4: Rear element");
        q4();

        System.out.println("\nQ5: Multiple operations");
        q5();

        System.out.println("\nEdge cases");
        edgeCases();
    }

    static Queue makeQueue(int[] values) {
        Queue q = new Queue(values.length);
        for (int i = 0; i < values.length; i++) {
            q.enqueue(values[i]);
        }
        return q;
    }

    static void q1() {
        int[] elements = {10, 20, 30, 40, 50};
        Queue q = makeQueue(elements);
        q.display();
    }

    static void q2() {
        Queue q = makeQueue(new int[]{10, 20, 30, 40, 50});
        System.out.println("Deleted Element: " + q.dequeue());
        q.display();
    }

    static void q3() {
        Queue q = makeQueue(new int[]{15, 25, 35, 45, 55});
        System.out.println("Front Element: " + q.getFront());
    }

    static void q4() {
        Queue q = makeQueue(new int[]{5, 10, 15, 20, 25});
        System.out.println("Rear Element: " + q.getRear());
    }

    static void q5() {
        Queue q = new Queue(5);
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        System.out.println("Deleted Element: " + q.dequeue());
        q.enqueue(40);
        q.enqueue(50);
        q.display();
        System.out.println("Front: " + q.getFront());
        System.out.println("Rear: " + q.getRear());
    }

    static void edgeCases() {
        Queue q = new Queue(3);

        q.dequeue();
        q.getFront();
        q.getRear();
        q.display();

        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        q.enqueue(4);
        q.display();

        q.dequeue();
        q.dequeue();
        q.dequeue();
        q.dequeue();
    }
}
