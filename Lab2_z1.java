import java.util.Random;

public class Lab2_z1 {
    public static void main(String[] args) {
        Random rnd = new Random();
        int [] arr = new int[8];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = 1 + rnd.nextInt(10);
            System.out.println(arr[i] + " ");
        }
        System.out.println();

        for (int i = 1; i < arr.length; i += 2) arr [i] = 0;
        for (int v : arr) System.out.println(v + " ");
        System.out.println();
    }
}