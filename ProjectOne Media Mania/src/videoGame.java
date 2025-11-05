public class videoGame extends Media{
    private String platform;
    private String genre;
    private String publisher;
    private double copiesSold;

    public videoGame(String title, String platform, String releaseYear, String genre,
                     String publisher, String copiesSold) {
        super(releaseYear, title);
        this.platform = platform;
        this.genre = genre;
        this.publisher = publisher;
        this.copiesSold = Double.parseDouble(copiesSold);

    }

    public double getCopiesSold() {
        return copiesSold;
    }

    public String getPublisher() {
        return publisher;
    }

    public String getGenre() {
        return genre;
    }

    public String getPlatform() {
        return platform;
    }
}
