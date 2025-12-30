import java.util.Scanner;

public class matrix_multi {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        while (true) {
            System.out.print("Введите количество строк первого массива: ");
            int num1_1 = scan.nextInt();
            System.out.print("Введите количество столбцов первого массива: ");
            int num1_2 = scan.nextInt();

            System.out.print("Введите количество строк второго массива: ");
            int num2_1 = scan.nextInt();
            System.out.print("Введите количество столбцов второго массива: ");
            int num2_2 = scan.nextInt();

            int[][] first = new int[num1_1][num1_2];
            int[][] second = new int[num2_1][num2_2];
            if (first[0].length != second.length) {
                System.out.println();
                System.out.println("Число столбцов первой матрицы должно быть равно числу строк второй матрицы!");
                System.out.println();
                continue;
            }

            System.out.println("Введите числа в первый массив по строчкам:");
            for (int a = 0; a < first.length; a++) {
                for (int b = 0; b < first[a].length; b++) {
                    first[a][b] = scan.nextInt();
                }
            }

            System.out.println("Введите числа во второй массив по строчкам:");
            for (int a = 0; a < second.length; a++) {
                for (int b = 0; b < second[a].length; b++) {
                    second[a][b] = scan.nextInt();
                }
            }

            int[][] res = multi(first, second);

            System.out.println();
            System.out.println("Результат умножения двух матриц:");
            for (int[] re : res) {
                for (int i : re) {
                    System.out.print(" " + i);
                }
                System.out.println();
            }
            break;
        }
    }

    public static int[][] multi(int[][] first, int[][] second) {
        int[][] res = new int[first.length][second[0].length];
        for (int a = 0; a < first.length; a++) {
            for (int b = 0; b < second[0].length; b++) {
                for (int c = 0; c < second.length; c++) {
                    res[a][b] += first[a][c] * second[c][b];
                }
            }
        }
        return res;
    }
}