import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ArtWorkTest {

    @Test
    void isAntique_ShouldReturnTrue_WhenOlderThan50Years() {
        ArtWork artWork = new ArtWork("Мона Ліза", 1503, 1000000, "Олія", "Леонардо да Вінчі");
        boolean result = artWork.isAntique(2026);
        assertTrue(result);
    }

    @Test
    void isAntique_ShouldReturnFalse_WhenNewerThan50Years() {
        ArtWork artWork = new ArtWork("Сучасне мистецтво", 2025, 500, "Акрил", "Новий автор");
        boolean result = artWork.isAntique(2026);
        assertFalse(result);
    }
}