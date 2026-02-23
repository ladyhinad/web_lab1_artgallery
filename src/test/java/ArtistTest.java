import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ArtistTest {

    //тести для методу getArtistStage()

    @Test
    void getArtistStage_ShouldReturnYoungTalent_WhenUnder30() {
        Artist artist = new Artist("Україна", 19, "Графіка", "Левицька", "Анна");
        assertEquals("Молодий талант", artist.getArtistStage());
    }

    @Test
    void getArtistStage_ShouldReturnMaster_WhenBetween30And60() {
        Artist artist = new Artist("Україна", 45, "Живопис", "Марчук", "Іван");
        assertEquals("Визнаний майстер", artist.getArtistStage());
    }

    @Test
    void getArtistStage_ShouldReturnLegend_WhenOver60() {
        Artist artist = new Artist("Україна", 70, "Наївне мистецтво", "Примаченко", "Марія");
        assertEquals("Легенда мистецтва", artist.getArtistStage());
    }

    //тести для методу isEligibleForFeaturedListing()

    @Test
    void isEligibleForFeaturedListing_ShouldReturnFalse_WhenUnder18() {
        Artist youngArtist = new Artist("Україна", 17, "Digital Art", "Коваленко", "Олег");
        //якщо жанр у тренді, неповнолітні не проходять
        assertFalse(youngArtist.isEligibleForFeaturedListing("Digital Art"));
    }

    @Test
    void isEligibleForFeaturedListing_ShouldReturnTrue_WhenAdultAndGenreMatches() {
        Artist artist = new Artist("Україна", 22, "Абстракція", "Бойко", "Максим");
        assertTrue(artist.isEligibleForFeaturedListing("Абстракція"));
    }

    @Test
    void isEligibleForFeaturedListing_ShouldReturnFalse_WhenAdultButGenreDoesNotMatch() {
        Artist artist = new Artist("Україна", 35, "Пейзаж", "Мельник", "Софія");
        assertFalse(artist.isEligibleForFeaturedListing("Портрет"));
    }
}