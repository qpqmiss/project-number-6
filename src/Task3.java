import java.util.Random;
import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Введіть розмір масиву: ");
        int size = scanner.nextInt();
        int[] array = new int[size];

        System.out.print("Початковий масив: ");
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(10); // Числа від 0 до 9 для зручності
            System.out.print(array[i] + " ");
        }
        System.out.println();

        System.out.print("Яке число замінити? ");
        int target = scanner.nextInt();

        System.out.print("На яке число замінити? ");
        int replacement = scanner.nextInt();

        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (array[i] == target) {
                array[i] = replacement;
                found = true;
            }
        }

        if (found) {
            System.out.print("Оновлений масив: ");
            for (int num : array) {
                System.out.print(num + " ");
            }
            System.out.println();
        } else {
            System.out.println("Число " + target + " не знайдено в масиві.");
        }
    }
}