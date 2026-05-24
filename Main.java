import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Abiturient[] abiturients = new Abiturient[5]; // мінімум 5

        System.out.println("=== ВВЕДЕННЯ ДАНИХ АБІТУРІЄНТІВ ===\n");

        // Введення даних
        for (int i = 0; i < abiturients.length; i++) {
            System.out.println("Абітурієнт #" + (i + 1));
            abiturients[i] = inputAbiturient(scanner, i + 1);
            System.out.println();
        }

        // Вивід усіх даних у таблиці
        printTableHeader();
        for (Abiturient a : abiturients) {
            a.printInfo();
        }
        System.out.println();

        // Меню
        while (true) {
            System.out.println("\n=== МЕНЮ ===");
            System.out.println("1. Список абітурієнтів з незадовільними оцінками (< 60)");
            System.out.println("2. Список абітурієнтів з середнім балом вище заданого");
            System.out.println("0. Вихід");
            System.out.print("Ваш вибір: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // очистка буфера

                if (choice == 0) break;

                switch (choice) {
                    case 1:
                        findUnsatisfactory(abiturients);
                        break;
                    case 2:
                        findAboveScore(abiturients, scanner);
                        break;
                    default:
                        System.out.println("Невірний вибір!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Помилка: введіть число!");
                scanner.nextLine();
            }
        }

        scanner.close();
        System.out.println("Програма завершена.");
    }

    // Метод введення одного абітурієнта з обробкою винятків
    private static Abiturient inputAbiturient(Scanner sc, int id) {
        String surname, address, phone;
        double score;

        System.out.print("Прізвище: ");
        surname = sc.nextLine();

        System.out.print("Адреса: ");
        address = sc.nextLine();

        System.out.print("Телефон: ");
        phone = sc.nextLine();

        while (true) {
            try {
                System.out.print("Середній бал (0.0 - 100.0): ");
                score = sc.nextDouble();
                sc.nextLine();

                if (score < 0 || score > 100) {
                    System.out.println("Помилка: бал повинен бути від 0 до 100. Повторіть.");
                    continue;
                }
                break;
            } catch (InputMismatchException e) {
                System.out.println("Помилка: введіть число (наприклад 78.5)!");
                sc.nextLine();
            }
        }

        return new Abiturient(id, surname, address, phone, score);
    }

    // Таблиця заголовок
    private static void printTableHeader() {
        System.out.println("======================================================================================");
        System.out.printf("%-5s %-15s %-25s %-15s %s%n", "ID", "Прізвище", "Адреса", "Телефон", "Середній бал");
        System.out.println("======================================================================================");
    }

    // Завдання 1: Незадовільні оцінки (< 60)
    private static void findUnsatisfactory(Abiturient[] array) {
        System.out.println("\n=== АБІТУРІЄНТИ З НЕЗАДОВІЛЬНИМИ ОЦІНКАМИ ===");
        boolean found = false;
        printTableHeader();
        for (Abiturient a : array) {
            if (a.getAverageScore() < 60) {
                a.printInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Не знайдено абітурієнтів з незадовільними оцінками.");
        }
    }

    // Завдання 2: Бал вище заданого
    private static void findAboveScore(Abiturient[] array, Scanner sc) {
        double minScore;
        while (true) {
            try {
                System.out.print("Введіть мінімальний середній бал: ");
                minScore = sc.nextDouble();
                sc.nextLine();
                break;
            } catch (InputMismatchException e) {
                System.out.println("Помилка: введіть число!");
                sc.nextLine();
            }
        }

        System.out.println("\n=== АБІТУРІЄНТИ З БАЛОМ ВИЩЕ " + minScore + " ===");
        boolean found = false;
        printTableHeader();
        for (Abiturient a : array) {
            if (a.getAverageScore() > minScore) {
                a.printInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Не знайдено абітурієнтів з балом вище " + minScore);
        }
    }
}