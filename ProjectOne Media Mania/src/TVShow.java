public class TVShow extends Media {
    private String director;
    private String country;
    private String rating;
    private String numSeasons;
    private String description;

    public TVShow(String title, String director, String country, String releaseYear, String rating, String numSeasons,
                  String description){
        super(releaseYear, title);
        this.director = director;
        this.country = country;
        this.rating = rating;
        this.numSeasons = numSeasons;
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public String getNumSeasons() {
        return numSeasons;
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
}
