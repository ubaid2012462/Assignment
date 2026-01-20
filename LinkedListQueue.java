public class LinkedListQueue {

    static class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }

    Node front, rear;

    void enqueue(int x) {
        Node n = new Node(x);
        if (rear == null) front = rear = n;
        else {
            rear.next = n;
            rear = n;
        }
    }

    int dequeue() {
        int x = front.data;
        front = front.next;
        if (front == null) rear = null;
        return x;
    }

    void findMinMax() {
        int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
        Node t = front;
        while (t != null) {
            min = Math.min(min, t.data);
            max = Math.max(max, t.data);
            t = t.next;
        }
        System.out.println(min + " " + max);
    }

    public static void main(String[] args) {
        LinkedListQueue q = new LinkedListQueue();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.findMinMax();
    }
}
