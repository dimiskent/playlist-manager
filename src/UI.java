import java.util.Scanner;

public class UI {
    private final Scanner scanner;
    private final Playlist playlist;
    public UI() {
        playlist = new Playlist();
        scanner = new Scanner(System.in);
        do {
            System.out.println("0) Exit Program");
            System.out.println("1) Import Song");
            System.out.println("2) Delete Song");
            System.out.println("3) Open Player");
        } while (processAndContinue(getInt(0, 3)));
    }
    public int getInt(int min, int max) {
        int n;
        while (true) {
            System.out.print("Choice: ");
            if(scanner.hasNextInt()) {
                n = scanner.nextInt();
                if(n <= max && n >= min)
                    break;
                else System.out.printf("Must be between %d and %d!\n", min, max);
            } else {
                scanner.next();
                System.out.println("Number required");
            }
        }
        scanner.nextLine(); // consume
        return n;
    }
    public boolean processAndContinue(int choice) {
        if(choice == 0) return false;
        if(choice >= 2 && playlist.getSongAmount() == 0) {
            System.out.println("Add some songs first!");
            return true;
        }
        switch (choice) {
            case 1:
                System.out.print("Enter name: ");
                String name = scanner.nextLine();
                System.out.print("Enter author: ");
                String author = scanner.nextLine();
                playlist.addSong(new Song(name, author));
                break;
            case 2:
                System.out.print("Enter name: ");
                playlist.removeSong(scanner.nextLine());
                break;
            case 3:
                startPlaylist();
                break;
        }
        return true;
    }
    public void startPlaylist() {
        playlist.showCurrent();
        do {
            playlist.showAll();
            System.out.println("(0) Exit (1) Previous (2) Next");
        } while (processPlaylistAndContinue(getInt(0,3)));
    }
    public boolean processPlaylistAndContinue(int choice) {
        if(choice == 0) return false;
        else if (choice == 1) playlist.playPrevious();
        else playlist.playNext();
        return true;
    }
}
