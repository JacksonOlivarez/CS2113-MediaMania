import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Manager {
    private static ArrayList<Media> library = new ArrayList<>();
    public boolean notFileFound = false;
    public Manager(String fileName){
        File file = new File(fileName);
        String filePath = file.getPath();

        processFile(filePath);
    }
    public void processFile(String filePath){
        try {
            File file = new File(filePath);
            Scanner scan = new Scanner(file);
            while (scan.hasNextLine()) {
                String current = scan.nextLine();

                if (current.isEmpty()){
                    continue;
                }

                processItem(current);
            }
        } catch (FileNotFoundException e) {
            System.out.println("ERROR: File not found.");
            notFileFound = true;

        }
    }
    public void processItem(String current){
        String[] results = current.split(",");
        // i = 0, index
        // i = 1, type - use to create object
        String type = results[1];
        switch (type) {
            // Determine what type of info is being given, then create an object based on that type.
            case "Movie":
                // Logic for Movie
                // 2 = title, 3 = Director, 4 = country, 5 = releaseYear, 6 = rating, 7 = duration, 8 = description
                Movie movie = new Movie(results[2], results[3], results[4], results[5], results[6],
                        results[7], results[8]);
                library.add(movie);
                break;
            case "Video Game":
                // Logic for Video Game
                // 2 = title, 3 = Console, 4 = releaseYear, 5 = Genre, 6 = publisher, 7 = copiesSold
                videoGame vg = new videoGame(results[2], results[3], results[4], results[5], results[6],
                        results[7]);
                library.add(vg);
                break;
            case "TV Show":
                // Logic for TV Show
                //2 = title, 3 = Director, 4 = country, 5 = releaseYear, 6 = rating, 7 = seasons, 8 = description
                TVShow tvshow = new TVShow(results[2], results[3], results[4], results[5], results[6],
                        results[7], results[8]);
                library.add(tvshow);
                break;
            case "Music Album":
                // Logic for Music Album
                // 2 = releaseYear, 3 = Artist, 4 = title, 5 = globalSales, 6 = tracks, 7 = duration, 8 = genre
                musicAlbum ma = new musicAlbum(results[2], results[3], results[4], results[5], results[6],
                        results[7], results[8]);
                library.add(ma);
                break;
        }


    }
    public String totalItems(){
        return ("Total number of objects: " + library.size());
    }
    public String totalType(Class<?> type){
        // Returns a string detailing the total number of items of a certain class.
        int count = 0;
        for (Object item : library){
            if (item.getClass() == type) {
                count++;
            }
        }
        return ("Total number of " + type.getSimpleName() + ": " + count);
    }
    public String findOldestItem() {
        // Returns a string detailing the oldest Item and type of the data.
        int oldestYear = Integer.MAX_VALUE;
        Media oldestItem = null;
        for (int i = 0; i < library.size(); i++) {
            Media currentItem = library.get(i);

            if (i == 0 || oldestYear > currentItem.getReleaseYear()){
                oldestYear = currentItem.getReleaseYear();
                oldestItem = currentItem;
            }

        }
        String result = "The oldest item was a ";
        if (oldestItem instanceof TVShow){
            result += ("TV Show named " + oldestItem.getTitle() + ".");
        } else if (oldestItem instanceof Movie){
            result += ("Movie named " + oldestItem.getTitle() + ".");
        } else if (oldestItem instanceof videoGame){
            result += ("Video Game named " + oldestItem.getTitle() + ".");
        } else if (oldestItem instanceof musicAlbum){
            result += ("Music Album named " + oldestItem.getTitle() + ".");
        } else {
            result = ("Error finding oldest item.");
        }
        return result;
    }
    public String getPopularMusic(){
        int highestSales = 0;
        musicAlbum mostPopular = null;
        for (Media item: library){
            if (item instanceof musicAlbum){
                if (((musicAlbum) item).getGlobalSales() > highestSales) {
                    highestSales = ((musicAlbum) item).getGlobalSales();
                    mostPopular = ((musicAlbum) item);
                }
            }
        }
        // Default Response
        String result = ("No Music Albums in list.");
        if (mostPopular != null) {
            result = ("The most popular music album is " + mostPopular.getTitle() + " with " + mostPopular.getGlobalSales() + "sales.");
        }
        return result;
    }
    public String getPopularGame(){
        double highestSales = 0;
        videoGame mostPopular = null;
        for (Media item: library){
            if (item instanceof videoGame){
                if (((videoGame) item).getCopiesSold() > highestSales) {
                    highestSales = ((videoGame) item).getCopiesSold();
                    mostPopular = ((videoGame) item);
                }
            }
        }
        // Default Response
        String result = ("No Video Games in list.");
        if (mostPopular != null) {
            result = ("The most popular video game is " + mostPopular.getTitle() + " with "
                    + mostPopular.getCopiesSold() + " million sales.");
        }
        return result;
    }
    public String getPopularRating(){
        // Make a Hashmap to store rating : count
        // If value doesnt exist, add it to map.
        // If it does, increase count by one.

        HashMap<String, Integer> ratings = new HashMap<String, Integer>();
        for (Media item : library) {
            if (item instanceof TVShow){
                // Check ratings and refer to hashmap
                String currentRating = ((TVShow) item).getRating();
                if (!ratings.containsKey(currentRating)){
                    ratings.put(currentRating, 0);
                } else {
                    // Rating already exists
                    ratings.put(currentRating, ratings.get(currentRating) + 1);
                }
            } else if (item instanceof Movie){
                // Check ratings and refer to hashmap
                String currentRating = ((Movie) item).getRating();
                if (!ratings.containsKey(currentRating)){
                    ratings.put(currentRating, 0);
                } else {
                    // Rating already exists
                    ratings.put(currentRating, ratings.get(currentRating) + 1);
                }
            }

        }
        // Done iterating through list
        // Return most common rating.

        int highestCount = 0;
        String highestRating = "";
        for (String rating : ratings.keySet()) {
            if (ratings.get(rating) > highestCount) {
                highestCount = ratings.get(rating);
                highestRating = rating;
            }
        }

        String result = ("No TV Shows or Movies found.");
        if (!highestRating.isEmpty()) {
            result = ("The most popular rating was " + highestRating + ", appearing " + highestCount + " times.");
        }
        return result;
    }
    public String getShortestMovie(){
        int shortestTime = Integer.MAX_VALUE;
        Movie shortestMovie = null;

        for (Media item : library) {
            if (item instanceof Movie) {
                if (((Movie) item).getDuration() < shortestTime){
                    shortestMovie = (Movie)item;
                    shortestTime = shortestMovie.getDuration();
                }
            }
        }
        String result = "No movies found in list.";
        if (shortestTime != Integer.MAX_VALUE){
            result = "The shortest movie is " + shortestMovie.getTitle() + ", with a length of "
                    + shortestTime + " minutes.";
        }
        return result;
    }
    public String getShortestAlbum(){
        double albumDuration = Double.MAX_VALUE;
        musicAlbum shortestAlbum = null;
        for (Media item : library) {
            if (item instanceof musicAlbum){
                if (((musicAlbum) item).getDuration() < albumDuration) {
                    albumDuration = ((musicAlbum) item).getDuration();
                    shortestAlbum = (musicAlbum) item;
                }

            }
        }
        String result = "No music albums found.";
        if (shortestAlbum != null){
            result = "The shortest music album is " + shortestAlbum.getTitle() + ", lasting "
                    + albumDuration + " minutes.";
        }
        return result;
    }

}