import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Gallery {
    private String platformName;
    private String websiteUrl;
    private List<Artist> artists;
    private List<ArtWork> artWorks;
    //конструктори
    public Gallery(String platformName, String websiteUrl) {
        this.platformName = platformName;
        this.websiteUrl = websiteUrl;
        this.artists = new ArrayList<>();
        this.artWorks = new ArrayList<>();
    }
    //геттери і сеттери
    public String getPlatformName() {
        return platformName;
    }

    public void setPlatformName(String platformName) {
        this.platformName = platformName;
    }

    public String getWebsiteUrl() {
        return websiteUrl;
    }

    public void setWebsiteUrl(String websiteUrl) {
        this.websiteUrl = websiteUrl;
    }

    public List<Artist> getArtists() {
        return artists;
    }

    public void setArtists(List<Artist> artists) {
        this.artists = artists;
    }

    public List<ArtWork> getArtWorks() {
        return artWorks;
    }

    public void setArtWorks(List<ArtWork> artWorks) {
        this.artWorks = artWorks;
    }
    //equals() та hashCode()
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Gallery gallery = (Gallery) o;
        return Objects.equals(platformName, gallery.platformName) && Objects.equals(websiteUrl, gallery.websiteUrl) && Objects.equals(artists, gallery.artists) && Objects.equals(artWorks, gallery.artWorks);
    }

    @Override
    public int hashCode() {
        return Objects.hash(platformName, websiteUrl, artists, artWorks);
    }
    //метод бізнес-логіки: обчислює усю вартість робіт у галереї
    public double calculateTotalCollectionValue() {
        double totalValue = 0;
        for (ArtWork artWork : artWorks) {
            totalValue += artWork.getPrice();
        }
        return totalValue;
    }
    //метод бізнес-логіки: додає картину до колекції, якщо її ціна більше 0
    public boolean addArtWork(ArtWork artWork) {
        if (artWork != null && artWork.getPrice() > 0) {
            this.artWorks.add(artWork);
            return true;
        }
        return false;
    }
}
