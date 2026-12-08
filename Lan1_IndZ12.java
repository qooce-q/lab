import java.util.Scanner;

public class Lan1_IndZ12 {
    public static void main(String[]args) {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Введите 3 числа: " );
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
        
        System.out.println("Введите границы промежутка [l, r]: ");
        int l = sc.nextInt(), r = sc.nextInt();

        for (int n: new int[]{a, b, c}) {
            if (n >= l && n <= r) {
                System.out.println(n + " входит в промежуток");
            }
        }
    }
}