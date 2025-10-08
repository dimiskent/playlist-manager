public class Song {
    private final String name;
    private final String author;
    public Song(String name, String author) {
        this.name = name;
        this.author = author;
    }
    public String toString() {
        return name + " by " + author;
    }
    public String getName() {
        return name;
    }
}
