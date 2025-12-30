import java.util.Arrays;
import java.util.Scanner;

public class bubble_sort {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Введите количество чисел в массиве: ");
        int num = scan.nextInt();

        System.out.println("Введите числа в массив: ");
        float[] massif = new float[num];
        for (int i = 0; i < massif.length; i++) {
            massif[i] = scan.nextFloat();
        }

        System.out.println("Массив до сортировки: " + Arrays.toString(massif));
        sort(massif);
        System.out.println("Массив после сортировки: " + Arrays.toString(massif));

        while (true) {
            System.out.println();
            System.out.println("1 -- Поиск элемента по индексу");
            System.out.println("2 -- Изменение положения всех значений");
            System.out.println("3 -- Выход из программы");
            System.out.println();
            System.out.print("Выберите действие: ");
            int act = scan.nextInt();

            if (act == 1) {
                int i = 0;
                while (true) {
                    i++;
                    if (i > 1) System.out.print("Введите индекс отсортированного массива для поиска элемента, для выхода введите '-1': ");
                    else System.out.print("Введите индекс отсортированного массива для поиска элемента: ");
                    int index = scan.nextInt();

                    if (index <= massif.length - 1 & index >= 0) {
                        System.out.println(massif[index]);
                    } else if (index == -1 & i > 1) break; else {
                        System.out.println("Введите правильный индекс!");
                    }
                }
            } else if (act == 2) {
                while (true) {
                    sort(massif);
                    System.out.println();
                    System.out.println("1 -- От минимального значения к максимальному");
                    System.out.println("2 -- От максимального значения к минимальному");
                    System.out.println("3 -- Выход из этого меню");
                    System.out.println();
                    System.out.print("Выберите действие: ");
                    int act_2 = scan.nextInt();

                    if (act_2 == 1) System.out.println("Получившийся массив: " + Arrays.toString(massif));
                    else if (act_2 == 2) {
                        for (int i = 0; i < massif.length / 2; i++) {
                            float temp = massif[i];
                            massif[i] = massif[massif.length - i - 1];
                            massif[massif.length - i - 1] = temp;
                        }
                        System.out.println("Получившийся массив: " + Arrays.toString(massif));
                    } else if (act_2 == 3) break; else {
                        System.out.println("Выберите число из данных цифр!");
                    }
                }
            } else if (act == 3) break; else {
                System.out.println("Выберите число из данных цифр!");
            }
        }
    }

    public static void sort(float[] massif) {
        float temp;
        for (int i = 0; i < massif.length; i++) {
            for (int j = i + 1; j < massif.length; j++) {
                if (massif[i] > massif[j]) {
                    temp = massif[i];
                    massif[i] = massif[j];
                    massif[j] = temp;
                }
            }
        }
    }
}