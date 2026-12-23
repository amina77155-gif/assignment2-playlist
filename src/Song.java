public class Song {
    private final String title;
    private final Artist artist;
    private final int seconds;
    private int plays = 0;
    private int likes = 0;

    public Song(String title, Artist artist, int seconds){
        this.title = (title == null || title.isBlank()) ? "Untitled" : title;
        this.artist = (artist != null) ? artist : new Artist(null, null, 0);
        this.seconds = (seconds >= 1 && seconds <= 3600) ? seconds : 0;
    }

    public String getTitle() {
        return title;
    }

    public Artist getArtist() {
        return artist;
    }

    public int getSeconds() {
        return seconds;
    }

    public int getPlays() {
        return plays;
    }

    public int getLikes() {
        return likes;
    }

    public void play(){
        plays++;
    }

    public boolean like(){
        if (likes == plays){
            return false;
        }
            likes++;
            return true;
    }

    public double likeRate(){
        double result;
        if (plays == 0.0){
            return 0.0;
        }
            return result = (double) likes / plays;
    }

    public String duration() {
        int m;
        int s;
        m = seconds / 60;
        s = seconds % 60;
        if (seconds != 0){
            return String.format("%d:%02d", m, s);
        }
            return "-:--";
    }

    @Override
    public String toString() {
        return title + " " + getArtist().getName() + " " + duration() + " " + plays + " " + likes ;
    }

}
