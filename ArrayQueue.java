public class ArrayQueue {

    int[] arr;
    int front = 0, rear = 0, size = 0;

    ArrayQueue(int c) {
        arr = new int[c];
    }

    void enqueue(int x) {
        if (size == arr.length) {
            int[] n = new int[arr.length * 2];
            for (int i = 0; i < size; i++)
                n[i] = arr[(front + i) % arr.length];
            arr = n;
            front = 0;
            rear = size;
        }
        arr[rear] = x;
        rear = (rear + 1) % arr.length;
        size++;
    }

    int dequeue() {
        int x = arr[front];
        front = (front + 1) % arr.length;
        size--;
        return x;
    }

    void display() {
        for (int i = 0; i < size; i++)
            System.out.print(arr[(front + i) % arr.length] + " ");
        System.out.println();
    }

    void findMinMax() {
        int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
        for (int i = 0; i < size; i++) {
            int v = arr[(front + i) % arr.length];
            min = Math.min(min, v);
            max = Math.max(max, v);
        }
        System.out.println(min + " " + max);
    }

    public static void main(String[] args) {
        ArrayQueue q = new ArrayQueue(3);
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.display();
        q.findMinMax();
    }
}
