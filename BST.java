public class BST {

    static class Node {
        int data;
        Node left, right;
        Node(int d) { data = d; }
    }

    Node root;

    Node insert(Node n, int d) {
        if (n == null) return new Node(d);
        if (d < n.data) n.left = insert(n.left, d);
        else n.right = insert(n.right, d);
        return n;
    }

    void insert(int d) {
        root = insert(root, d);
    }

    void inorder(Node n) {
        if (n != null) {
            inorder(n.left);
            System.out.print(n.data + " ");
            inorder(n.right);
        }
    }

    void preorder(Node n) {
        if (n != null) {
            System.out.print(n.data + " ");
            preorder(n.left);
            preorder(n.right);
        }
    }

    void postorder(Node n) {
        if (n != null) {
            postorder(n.left);
            postorder(n.right);
            System.out.print(n.data + " ");
        }
    }

    boolean search(Node n, int k) {
        if (n == null) return false;
        if (n.data == k) return true;
        return k < n.data ? search(n.left, k) : search(n.right, k);
    }

    Node delete(Node n, int k) {
        if (n == null) return null;
        if (k < n.data) n.left = delete(n.left, k);
        else if (k > n.data) n.right = delete(n.right, k);
        else {
            if (n.left == null) return n.right;
            if (n.right == null) return n.left;
            n.data = min(n.right);
            n.right = delete(n.right, n.data);
        }
        return n;
    }

    int min(Node n) {
        while (n.left != null) n = n.left;
        return n.data;
    }

    int max(Node n) {
        while (n.right != null) n = n.right;
        return n.data;
    }

    int countNodes(Node n) {
        return n == null ? 0 : 1 + countNodes(n.left) + countNodes(n.right);
    }

    int countLeaves(Node n) {
        if (n == null) return 0;
        if (n.left == null && n.right == null) return 1;
        return countLeaves(n.left) + countLeaves(n.right);
    }

    int height(Node n) {
        return n == null ? -1 : 1 + Math.max(height(n.left), height(n.right));
    }

    public static void main(String[] args) {
        BST b = new BST();
        int[] a = {50, 30, 70, 20, 40, 60, 80};
        for (int x : a) b.insert(x);
        b.inorder(b.root); System.out.println();
        b.preorder(b.root); System.out.println();
        b.postorder(b.root); System.out.println();
        System.out.println(b.search(b.root, 60));
        b.root = b.delete(b.root, 80);
        System.out.println(b.min(b.root));
        System.out.println(b.max(b.root));
        System.out.println(b.countNodes(b.root));
        System.out.println(b.countLeaves(b.root));
        System.out.println(b.height(b.root));
    }
}
