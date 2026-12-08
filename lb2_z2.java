package app;

import java.util.Random;
import java.util.Scanner;

public class lb2_z2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // 1. Ввод размерности матрицы n
        System.out.print("Введите размерность матрицы n: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Размерность должна быть больше 0.");
            scanner.close();
            return;
        }

        int[][] matrix = new int[n][n];

        // 2. Заполнение матрицы случайными числами от -n до n
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = random.nextInt(2 * n + 1) - n;
            }
        }

        System.out.println("\nИсходная матрица:");
        printMatrix(matrix);

        // 3. Ввод координат места, куда нужно переместить минимум (считаем с 1)
        System.out.print("\nВведите номер целевой строки (от 1 до " + n + "): ");
        int targetRow = scanner.nextInt() - 1;
        System.out.print("Введите номер целевого столбца (от 1 до " + n + "): ");
        int targetCol = scanner.nextInt() - 1;

        if (targetRow < 0 || targetRow >= n || targetCol < 0 || targetCol >= n) {
            System.out.println("Ошибка: координаты выходят за пределы матрицы.");
            scanner.close();
            return;
        }

        // 4. Поиск минимального элемента
        int minVal = matrix[0][0];
        int minRow = 0;
        int minCol = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] < minVal) {
                    minVal = matrix[i][j];
                    minRow = i;
                    minCol = j;
                }
            }
        }

        System.out.printf("\nМинимальный элемент: %d (строка %d, столбец %d)%n",
                minVal, minRow + 1, minCol + 1);

        // 5. Перестановка строк
        if (minRow != targetRow) {
            int[] tempRow = matrix[minRow];
            matrix[minRow] = matrix[targetRow];
            matrix[targetRow] = tempRow;
        }

        // 6. Перестановка столбцов
        if (minCol != targetCol) {
            for (int i = 0; i < n; i++) {
                int temp = matrix[i][minCol];
                matrix[i][minCol] = matrix[i][targetCol];
                matrix[i][targetCol] = temp;
            }
        }

        System.out.println("\nМатрица после перемещения минимального элемента:");
        printMatrix(matrix);

        scanner.close();
    }

    private static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.printf("%4d", val);
            }
            System.out.println();
        }
    }
}

