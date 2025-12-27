import java.util.Random;
import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Введіть розмір масиву: ");
        int size = scanner.nextInt();
        int[] array = new int[size];

        System.out.print("Масив: ");
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(100);
            System.out.print(array[i] + " ");
        }
        System.out.println();

        System.out.println("Що перевірити?");
        System.out.println("1 - На зростання");
        System.out.println("2 - На спадання");
        int choice = scanner.nextInt();

        boolean isSorted = true;

        if (choice == 1) {
            for (int i = 0; i < array.length - 1; i++) {
                if (array[i] > array[i + 1]) {
                    isSorted = false;
                    break;
                }
            }
            System.out.println("Масив зростає: " + isSorted);
        } else if (choice == 2) {
            for (int i = 0; i < array.length - 1; i++) {
                if (array[i] < array[i + 1]) {
                    isSorted = false;
                    break;
                }
            }
            System.out.println("Масив спадає: " + isSorted);
        } else {
            System.out.println("Невірний вибір.");
        }
    }
}