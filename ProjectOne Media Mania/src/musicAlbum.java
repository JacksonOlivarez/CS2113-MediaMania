public class musicAlbum extends Media {
    private String artist;
    private int globalSales;
    private int tracks;
    private double duration;
    private String genre;

    public musicAlbum( String releaseYear, String artist, String title, String globalSales,
                      String tracks, String duration, String genre){
        super(releaseYear, title);
        this.artist = artist;
        this.globalSales = Integer.parseInt(globalSales);
        this.tracks = Integer.parseInt(tracks);
        this.duration = Double.parseDouble(duration);
        this.genre = genre;
    }

    public int getGlobalSales() {
        return globalSales;
    }

    public int getTracks() {
        return tracks;
    }

    public String getGenre() {
        return genre;
    }

    public double getDuration() {
        return duration;
    }

    public String getArtist() {
        return artist;
    }
}
