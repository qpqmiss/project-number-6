import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть кількість кутів багатокутника: ");
        int n = scanner.nextInt();

        int[] angles = new int[n];
        int sumOfAngles = 0;

        System.out.println("Введіть " + n + " кутів (через пробіл): ");
        for (int i = 0; i < n; i++) {
            angles[i] = scanner.nextInt();
            sumOfAngles += angles[i];
        }

        int theoreticalSum = 180 * (n - 2);

        System.out.println("Сума введених кутів: " + sumOfAngles);
        System.out.println("Необхідна сума: " + theoreticalSum);

        if (sumOfAngles == theoreticalSum && n > 2) {
            System.out.println("Такий багатокутник може існувати.");
        } else {
            System.out.println("Такий багатокутник НЕ може існувати.");
        }
    }
}