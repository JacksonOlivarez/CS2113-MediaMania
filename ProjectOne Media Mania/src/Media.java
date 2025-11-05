public class Media {
    private int releaseYear;
    private String title;

    public Media(String releaseYear, String title){
        this.releaseYear=Integer.parseInt(releaseYear);
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public int getReleaseYear() {
        return releaseYear;
    }
}
