public class DoublyLinkedList {

    static class Node {
        int data;
        Node prev, next;
        Node(int d) { data = d; }
    }

    Node head, tail;

    void insertBeginning(int d) {
        Node n = new Node(d);
        if (head == null) head = tail = n;
        else {
            n.next = head;
            head.prev = n;
            head = n;
        }
    }

    void insertEnd(int d) {
        Node n = new Node(d);
        if (tail == null) head = tail = n;
        else {
            tail.next = n;
            n.prev = tail;
            tail = n;
        }
    }

    void deleteFirst() {
        if (head == null) return;
        if (head == tail) head = tail = null;
        else {
            head = head.next;
            head.prev = null;
        }
    }

    void deleteLast() {
        if (tail == null) return;
        if (head == tail) head = tail = null;
        else {
            tail = tail.prev;
            tail.next = null;
        }
    }

    void deleteByValue(int v) {
        Node t = head;
        while (t != null && t.data != v) t = t.next;
        if (t == null) return;
        if (t == head) deleteFirst();
        else if (t == tail) deleteLast();
        else {
            t.prev.next = t.next;
            t.next.prev = t.prev;
        }
    }

    void deleteBeforeValue(int v) {
        Node t = head;
        while (t != null && t.data != v) t = t.next;
        if (t == null || t.prev == null) return;
        deleteByValue(t.prev.data);
    }

    void deleteAfterValue(int v) {
        Node t = head;
        while (t != null && t.data != v) t = t.next;
        if (t == null || t.next == null) return;
        deleteByValue(t.next.data);
    }

    void displayForward() {
        Node t = head;
        while (t != null) {
            System.out.print(t.data + " ");
            t = t.next;
        }
        System.out.println();
    }

    void displayBackward() {
        Node t = tail;
        while (t != null) {
            System.out.print(t.data + " ");
            t = t.prev;
        }
        System.out.println();
    }

    void findMinMax() {
        int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
        Node t = head;
        while (t != null) {
            min = Math.min(min, t.data);
            max = Math.max(max, t.data);
            t = t.next;
        }
        System.out.println(min + " " + max);
    }

    public static void main(String[] args) {
        DoublyLinkedList d = new DoublyLinkedList();
        d.insertBeginning(10);
        d.insertBeginning(20);
        d.insertEnd(30);
        d.insertEnd(40);
        d.insertEnd(5);
        d.insertEnd(50);
        d.displayForward();
        d.displayBackward();
        d.deleteFirst();
        d.deleteLast();
        d.deleteByValue(20);
        d.deleteBeforeValue(30);
        d.deleteAfterValue(20);
        d.findMinMax();
    }
}
