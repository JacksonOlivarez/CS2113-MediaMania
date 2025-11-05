public class Movie extends Media{
    private String director;
    private String country;
    private String rating;
    private int duration;
    private String description;

    public Movie(String title, String director, String country, String releaseYear, String rating,
                 String duration, String description) {
        super(releaseYear, title);
        this.director = director;
        this.country = country;
        this.rating = rating;
        this.duration = Integer.parseInt(duration);
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public String getCountry() {
        return country;
    }

    public String getDirector() {
        return director;
    }

    public String getRating() {
        return rating;
    }

    public int getDuration() {
        return duration;
    }
}
