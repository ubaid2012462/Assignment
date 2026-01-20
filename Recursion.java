public class Recursion {

    static int factorial(int n) {
        return n == 0 ? 1 : n * factorial(n - 1);
    }

    static int fibonacci(int n) {
        return n <= 1 ? n : fibonacci(n - 1) + fibonacci(n - 2);
    }

    static int sumArray(int[] a, int i) {
        return i == a.length ? 0 : a[i] + sumArray(a, i + 1);
    }

    static boolean isSorted(int[] a, int i) {
        return i == a.length - 1 || (a[i] <= a[i + 1] && isSorted(a, i + 1));
    }

    static int minArray(int[] a, int i) {
        return i == a.length - 1 ? a[i] : Math.min(a[i], minArray(a, i + 1));
    }

    static int maxArray(int[] a, int i) {
        return i == a.length - 1 ? a[i] : Math.max(a[i], maxArray(a, i + 1));
    }

    public static void main(String[] args) {
        int[] a = {2, 4, 6, 8};
        int[] b = {3, 5, 7, 9};
        System.out.println(factorial(5));
        System.out.println(fibonacci(6));
        System.out.println(sumArray(a, 0));
        System.out.println(isSorted(b, 0));
        System.out.println(minArray(a, 0));
        System.out.println(maxArray(a, 0));
    }
}
