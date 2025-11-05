import java.util.Scanner;

public class Driver {
    public static void main(String[] args){
        // Create a Manager
        // Take in file name + process items
        // Call all analysis methods
        // Profit

        Scanner scan = new Scanner(System.in);
        System.out.println("Starting Media Mania...");
        System.out.print("Enter File Name: \n> ");
        String fileName = scan.nextLine();

        Manager manager = new Manager(fileName);

        if (!manager.notFileFound) {
            System.out.println(manager.totalItems());
            System.out.println(manager.totalType(Movie.class));
            System.out.println(manager.totalType(TVShow.class));
            System.out.println(manager.totalType(videoGame.class));
            System.out.println(manager.totalType(musicAlbum.class));
            System.out.println(manager.findOldestItem());
            System.out.println(manager.getPopularMusic());
            System.out.println(manager.getPopularGame());
            System.out.println(manager.getPopularRating());
            System.out.println(manager.getShortestMovie());
            System.out.println(manager.getShortestAlbum());
        }


    }
}
