import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Playlist {
    private final List<Song> songs;
    private int index = 1;
    public Playlist() {
        songs = new ArrayList<>();
    }
    public int getSongAmount() {
        return songs.size();
    }
    public void playPrevious() {
        index--;
        if(index == 0) index = songs.size();
        showCurrent();
    }
    public void playNext() {
        index++;
        if(index > songs.size()) index = 1;
        showCurrent();
    }
    public void showCurrent() {
        if(songs.size() < index) index = 1;
        System.out.println("Currently playing: " + songs.get(index-1).toString());
    }
    public void removeSong(String name) {
        Iterator<Song> it = songs.iterator();
        while (it.hasNext()) {
            Song song = it.next();
            if(song.getName().equalsIgnoreCase(name)) {
                it.remove();
                System.out.println("Song removal task done.");
            }
        }
    }
    public void addSong(Song song) {
        songs.add(song);
        System.out.println("Song added!");
    }

    public void showAll() {
        int i = 1;
        for (Song song : songs) {
            System.out.print(i == index ? "[X] " : "[ ] ");
            System.out.println(song.toString());
            i++;
        }
    }
}
