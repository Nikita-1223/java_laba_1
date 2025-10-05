import java.util.Scanner;

public class task_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите размер массива N: ");
        int n = scanner.nextInt();

        int[] array = new int[n];
        System.out.println("Введите " + n + " элементов массива через пробелы:");

        for (int i = 0; i < n; i++) {
            while (!scanner.hasNextInt()) {
                System.out.println("Ошибка! Повторите ввод элемента:");
                scanner.next();
            }
            array[i] = scanner.nextInt();
        }

        int[] temp = new int[n];
        int newSize = 0;

        for (int i = 0; i < n; i++) {
            boolean found = false;
            for (int j = 0; j < newSize; j++) {
                if (temp[j] == array[i]) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                temp[newSize] = array[i];
                newSize++;
            }
        }

        System.out.println("\nРазмер нового массива: " + newSize);
        System.out.print("Элементы нового массива: ");
        for (int i = 0; i < newSize; i++) {
            System.out.print(temp[i] + " ");
        }
    }
}