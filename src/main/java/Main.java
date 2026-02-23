import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //створюємо головні об'єкти програми
        Scanner scanner = new Scanner(System.in);
        Gallery gallery = new Gallery("KPI Art Space", "kpi-art.com");
        GalleryFileManager fileManager = new GalleryFileManager();

        boolean running = true;

        while (running) {
            System.out.println("\n=== Головне Меню Галереї ===");
            System.out.println("1. Додати нову картину");
            System.out.println("2. Показати всі картини в галереї");
            System.out.println("3. Обчислити загальну вартість колекції");
            System.out.println("4. Експортувати галерею у файл (CSV)");
            System.out.println("5. Імпортувати картини з файлу (CSV)");
            System.out.println("0. Вийти з програми");
            System.out.print("Оберіть опцію: ");

            String choice = scanner.nextLine(); //зчитуємо вибір користувача

            switch (choice) {
                case "1":
                    System.out.print("Введіть назву картини: ");
                    String name = scanner.nextLine();

                    System.out.print("Введіть рік створення: ");
                    int year = Integer.parseInt(scanner.nextLine());

                    System.out.print("Введіть ціну: ");
                    double price = Double.parseDouble(scanner.nextLine());

                    System.out.print("Введіть матеріал/категорію (наприклад, Олія): ");
                    String material = scanner.nextLine();

                    System.out.print("Введіть ім'я автора: ");
                    String author = scanner.nextLine();

                    ArtWork newArt = new ArtWork(name, year, price, material, author);
                    if (gallery.addArtWork(newArt)) {
                        System.out.println("= Картину успішно додано! =");
                    } else {
                        System.out.println("= Помилка! Картина не додана (можливо, ціна <= 0). =");
                    }
                    break;

                case "2":
                    List<ArtWork> works = gallery.getArtWorks();
                    if (works.isEmpty()) {
                        System.out.println("Галерея поки що порожня.");
                    } else {
                        System.out.println("\n--- Список картин ---");
                        for (ArtWork w : works) {
                            System.out.println("- " + w.getName() + " (" + w.getCreateYear() + ") | Автор: " + w.getArtistName() + " | Ціна: " + w.getPrice());
                        }
                    }
                    break;

                case "3":
                    System.out.println("Загальна вартість колекції: " + gallery.calculateTotalCollectionValue());
                    break;

                case "4":
                    System.out.print("Введіть назву файлу для експорту (наприклад, gallery.csv): ");
                    String exportFile = scanner.nextLine();
                    fileManager.exportToFile(gallery.getArtWorks(), exportFile);
                    break;

                case "5":
                    System.out.print("Введіть назву файлу для імпорту (наприклад, gallery.csv): ");
                    String importFile = scanner.nextLine();
                    List<ArtWork> imported = fileManager.importFromFile(importFile);
                    for (ArtWork aw : imported) {
                        gallery.addArtWork(aw); //додаємо зчитані картини в нашу галерею
                    }
                    break;

                case "0":
                    running = false;
                    System.out.println("= Дякуємо за використання програми. До побачення! =");
                    break;

                default:
                    System.out.println("Невідома опція. Будь ласка, введіть число від 0 до 5.");
            }
        }

        scanner.close(); //закриваємо сканер після завершення роботи
    }
}