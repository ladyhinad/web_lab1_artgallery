import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class GalleryFileManager {

    //сортування картин за ціною (від найдешевшої до найдорожчої)
    public List<ArtWork> sortArtWorksByPrice(List<ArtWork> artWorks) {
        List<ArtWork> sortedList = new ArrayList<>(artWorks);
        sortedList.sort(Comparator.comparingDouble(ArtWork::getPrice));
        return sortedList;
    }

    //метод експорту (запис у файл CSV)
    public void exportToFile(List<ArtWork> artWorks, String filePath) {
        //сортуємо список перед записом
        List<ArtWork> sortedArtWorks = sortArtWorksByPrice(artWorks);

        //відкриваємо файл для запису (якщо його немає - він створиться)
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            writer.println("Name,Year,Price,Material,Author"); //заголовок таблиці
            for (ArtWork artWork : sortedArtWorks) {
                writer.println(artWork.getName() + "," +
                        artWork.getCreateYear() + "," +
                        artWork.getPrice() + "," +
                        artWork.getCategory() + "," +
                        artWork.getArtistName());
            }
            System.out.println("Експорт завершено! Файл: " + filePath);
        } catch (IOException e) {
            System.out.println("Помилка при записі у файл: " + e.getMessage());
        }
    }

    //метод імпорту (читання з файлу CSV)
    public List<ArtWork> importFromFile(String filePath) {
        List<ArtWork> importedArtWorks = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line = reader.readLine(); //читаємо і пропускаємо перший рядок (заголовок)

            //читаємо файл рядок за рядком
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(","); //розбиваємо рядок на частини по комі

                if (parts.length == 5) {
                    String name = parts[0];
                    int year = Integer.parseInt(parts[1]);
                    double price = Double.parseDouble(parts[2]);
                    String material = parts[3];
                    String author = parts[4];

                    //створюємо нову картину з прочитаних даних і додаємо у список
                    importedArtWorks.add(new ArtWork(name, year, price, material, author));
                }
            }
            System.out.println("Імпорт завершено! Зчитано картин: " + importedArtWorks.size());
        } catch (IOException e) {
            System.out.println("Помилка при читанні файлу: " + e.getMessage());
        }

        return importedArtWorks;
    }
}