
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GalleryTest {

    @Test
    void addArtWork_ShouldReturnTrueAndAdd_WhenArtWorkIsValid() {
        Gallery gallery = new Gallery("Art Kyiv", "artkyiv.com");
        ArtWork artWork = new ArtWork("Соняшники", 1888, 777000, "Олія", "Ван Гог");

        boolean result = gallery.addArtWork(artWork);

        assertTrue(result); //перевіряємо, що метод повернув true
        assertEquals(1, gallery.getArtWorks().size()); //перевіряємо, що картина додалась у список
    }

    @Test
    void addArtWork_ShouldReturnFalse_WhenArtWorkIsNull() {
        Gallery gallery = new Gallery("Art Kyiv", "artkyiv.com");

        boolean result = gallery.addArtWork(null); //тестуємо null дані

        assertFalse(result); //метод має відхилити таку "картину"
        assertEquals(0, gallery.getArtWorks().size()); //список має залишитись порожнім
    }

    @Test
    void addArtWork_ShouldReturnFalse_WhenPriceIsZeroOrNegative() {
        Gallery gallery = new Gallery("Art Kyiv", "artkyiv.com");
        ArtWork freeArtWork = new ArtWork("Безкоштовний ескіз", 2024, 0, "Олівець", "Студент");

        boolean result = gallery.addArtWork(freeArtWork); //тестуємо невалідну ціну

        assertFalse(result);
        assertEquals(0, gallery.getArtWorks().size());
    }

    @Test
    void calculateTotalCollectionValue_ShouldReturnCorrectSum() {
        Gallery gallery = new Gallery("Art Kyiv", "artkyiv.com");

        gallery.addArtWork(new ArtWork("Картина 1", 2020, 1000, "Олія", "Автор 1"));
        gallery.addArtWork(new ArtWork("Картина 2", 2021, 2500, "Акрил", "Автор 2"));

        double totalValue = gallery.calculateTotalCollectionValue();

        assertEquals(3500.0, totalValue); //сума має бути точно 3500
    }

    @Test
    void calculateTotalCollectionValue_ShouldReturnZero_WhenGalleryIsEmpty() {
        Gallery gallery = new Gallery("Art Kyiv", "artkyiv.com"); //порожня галерея

        double totalValue = gallery.calculateTotalCollectionValue();

        assertEquals(0.0, totalValue); //сума має бути 0
    }
}