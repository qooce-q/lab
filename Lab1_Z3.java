public class Lab1_Z3 {
    public static void main(String[] args) {
        int n = 10;
        long a = 1, b = 1;
        System.out.println(a + " " + b + " ");
        for (int i = 2; i < n; i++) {
            long next = a + b;
            System.out.println(next + " ");
            a = b;
            b = next;
        }
        System.out.println();
    }
}
