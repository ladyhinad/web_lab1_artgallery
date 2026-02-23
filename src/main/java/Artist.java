import java.util.Objects;

public class Artist {
    private String name;
    private String surname;
    private String genre;
    private int age;
    private String country;
    //конструктор
    public Artist(String country, int age, String genre, String surname, String name) {
        this.country = country;
        this.age = age;
        this.genre = genre;
        this.surname = surname;
        this.name = name;
    }
    //геттери і сеттери
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
    //equals() та hashCode()
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Artist artist = (Artist) o;
        return age == artist.age && Objects.equals(name, artist.name) && Objects.equals(surname, artist.surname) && Objects.equals(genre, artist.genre) && Objects.equals(country, artist.country);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, surname, genre, age, country);
    }
    //метод бізнес-логіки: статус митця на основі його віку
    public String getArtistStage() {
        if (this.age < 30) {
            return "Молодий талант";
        } else if (this.age <= 60) {
            return "Визнаний майстер";
        } else {
            return "Легенда мистецтва";
        }
    }
    //метод бізнес-логіки: чи може автор потрапити в топ на головну сторінку сайту
    public boolean isEligibleForFeaturedListing(String trendingGenre) {
        if (this.age < 18) {
            //неповнолітні автори публікуються, але не потрапляють у топ
            return false;
        } else if (this.genre.equalsIgnoreCase(trendingGenre)) {
            return true;
        } else {
            return false;
        }
    }
}
