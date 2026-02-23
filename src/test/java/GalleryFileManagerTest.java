import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GalleryFileManagerTest {

    @Test
    void sortArtWorksByPrice_ShouldSortCorrectly_UsingManualMocks() {
        GalleryFileManager manager = new GalleryFileManager();

        //створюємо моки на базі класу ArtWork
        ArtWork expensiveMock = new ArtWork("Дорога", 2020, 10000.0, "Олія", "Автор");
        ArtWork cheapMock = new ArtWork("Дешева", 2020, 500.0, "Олія", "Автор");

        List<ArtWork> list = Arrays.asList(expensiveMock, cheapMock);

        //викликаємо метод сортування
        List<ArtWork> sortedList = manager.sortArtWorksByPrice(list);

        //перевіряємо, що дешева картина стала першою
        assertEquals(500.0, sortedList.get(0).getPrice());
        assertEquals(10000.0, sortedList.get(1).getPrice());
    }

    @Test
    void exportToFile_ShouldWriteCorrectCsv_UsingManualMocks(@TempDir Path tempDir) throws Exception {
        GalleryFileManager manager = new GalleryFileManager();

        //створюємо тимчасовий файл, який сам видалиться після тесту
        File tempFile = tempDir.resolve("test_export.csv").toFile();

        //мок-об'єкт для запису
        ArtWork mockArt = new ArtWork("Тестова Картина", 2026, 3000.0, "Акварель", "Тестовий Автор");

        //експортуємо
        manager.exportToFile(Arrays.asList(mockArt), tempFile.getAbsolutePath());

        //читаємо файл і перевіряємо, чи правильно записалося
        List<String> lines = Files.readAllLines(tempFile.toPath());
        assertEquals(2, lines.size()); // 1 рядок заголовок + 1 рядок даних
        assertEquals("Name,Year,Price,Material,Author", lines.get(0));
        assertEquals("Тестова Картина,2026,3000.0,Акварель,Тестовий Автор", lines.get(1));
    }

    @Test
    void importFromFile_ShouldReadCorrectly(@TempDir Path tempDir) throws Exception {
        GalleryFileManager manager = new GalleryFileManager();
        File tempFile = tempDir.resolve("test_import.csv").toFile();

        //штучно створюємо файл із даними для читання
        try (PrintWriter writer = new PrintWriter(new FileWriter(tempFile))) {
            writer.println("Name,Year,Price,Material,Author");
            writer.println("Мок Картина,2020,1500.0,Олія,Мок Автор");
        }

        //імпортуємо
        List<ArtWork> imported = manager.importFromFile(tempFile.getAbsolutePath());

        //перевіряємо
        assertEquals(1, imported.size());
        assertEquals("Мок Картина", imported.get(0).getName());
        assertEquals(1500.0, imported.get(0).getPrice());
    }
}