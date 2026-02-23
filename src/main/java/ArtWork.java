import java.util.Objects;

public class ArtWork {
    private String name;
    private int createYear;
    private double price;
    private String category;
    private String artistName;
//конструктор
    public ArtWork(String name, int createYear, double price,
                   String category, String artistName) {
        this.name = name;
        this.createYear = createYear;
        this.price = price;
        this.category = category;
        this.artistName = artistName;
    }
//геттери і сеттери
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCreateYear() {
        return createYear;
    }

    public void setCreateYear(int createYear) {
        this.createYear = createYear;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getArtistName() {
        return artistName;
    }

    public void setArtistName(String artistName) {
        this.artistName = artistName;
    }
    //equals() та hashCode()
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ArtWork artWork = (ArtWork) o;
        return createYear == artWork.createYear && Double.compare(price, artWork.price) == 0 && Objects.equals(name, artWork.name) && Objects.equals(category, artWork.category) && Objects.equals(artistName, artWork.artistName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, createYear, price, category, artistName);
    }
    //метод бізнес-логіки: чи є твір антикваріатом (вік понад 50 років)
    public boolean isAntique(int currentYear) {
        return (currentYear - this.createYear) > 50;
    }
    //метод бізнес-логіки: визначає категорію преміальності роботи
    public String getValuationCategory() {
        if (this.price >= 10000) {
            return "Ексклюзив (Masterpiece)";
        } else if (this.price >= 1000) {
            return "Преміум колекція";
        } else {
            return "Стандартна експозиція";
        }
    }
}