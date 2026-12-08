public class Lab1_Z4 {
    public static void main(String[] args) {
        int n = 5;
        long result = 1;

        for (int i = 2; i <= n; i++) {
            result *= i;
        }

        System.out.println(n + "! = " + result);
    }
}
