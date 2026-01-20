public class Searching {

    static int binarySearchIterative(int[] a, int k) {
        int l = 0, h = a.length - 1;
        while (l <= h) {
            int m = (l + h) / 2;
            if (a[m] == k) return m;
            if (a[m] < k) l = m + 1;
            else h = m - 1;
        }
        return -1;
    }

    static int binarySearchRecursive(int[] a, int k, int l, int h) {
        if (l > h) return -1;
        int m = (l + h) / 2;
        if (a[m] == k) return m;
        if (a[m] < k) return binarySearchRecursive(a, k, m + 1, h);
        return binarySearchRecursive(a, k, l, m - 1);
    }

    static int linearSearchRecursive(int[] a, int k, int i) {
        if (i == a.length) return -1;
        if (a[i] == k) return i;
        return linearSearchRecursive(a, k, i + 1);
    }

    static int findMin(int[] a, int i) {
        if (i == a.length - 1) return a[i];
        return Math.min(a[i], findMin(a, i + 1));
    }

    static int findMax(int[] a, int i) {
        if (i == a.length - 1) return a[i];
        return Math.max(a[i], findMax(a, i + 1));
    }

    public static void main(String[] args) {
        int[] a = {3, 8, 12, 20, 25, 30};
        System.out.println(binarySearchIterative(a, 20));
        System.out.println(binarySearchRecursive(a, 25, 0, a.length - 1));
        System.out.println(linearSearchRecursive(a, 12, 0));
        System.out.println(findMin(a, 0));
        System.out.println(findMax(a, 0));
    }
}
