public class LabTests {

    private static int passed = 0;
    private static int failed = 0;

    public static void check(String name, boolean condition) {
        if (condition) {
            System.out.println("PASS: " + name);
            passed++;
        } else {
            System.out.println("FAIL: " + name);
            failed++;
        }
    }

    public static void main(String[] args) {

        Artist artist = new Artist("Adele", "pop", 2006);

        Song song1 = new Song("Hello", artist, 295);
        Song song2 = new Song("Skyfall", artist, 289);
        Song song3 = new Song("Amina", artist, 212);

        Playlist playlist = new Playlist("Favorites", 3);


        check("Artist name", artist.getName().equals("Adele"));

        check("Add first song", playlist.add(song1));

        check("Add second song", playlist.add(song2));

        check("Playlist count", playlist.getCount() == 2);

        check("Total seconds", playlist.totalSeconds() == 584);

        playlist.playAll();

        check("Play all songs",
                song1.getPlays() == 1 && song2.getPlays() == 1);

        check("Like a played song", song1.like());


        Playlist small = new Playlist("Small", 0);

        check("Minimum capacity", small.getCapacity() == 1);

        Playlist large = new Playlist("Large", 101);

        check("Maximum capacity", large.getCapacity() == 100);

        Song shortest = new Song("Short", artist, 1);

        check("Minimum duration", shortest.getSeconds() == 1);

        Song longest = new Song("Long", artist, 3600);

        check("Maximum duration", longest.getSeconds() == 3600);


        check("Reject null song", !playlist.add(null));

        check("Reject duplicate song", !playlist.add(song1));

        check("Invalid negative index", playlist.get(-1) == null);

        check("Invalid upper index",
                playlist.get(playlist.getCount()) == null);

        check("Invalid removal", playlist.remove(10) == null);

        check("Cannot move first song up", !playlist.moveUp(0));

        Artist invalidArtist = new Artist(null, "", 1800);

        check("Default artist name",
                invalidArtist.getName().equals("Unknown artist"));

        Song invalidSong = new Song(null, null, -10);

        check("Invalid duration", invalidSong.getSeconds() == 0);

        check("Cannot like unplayed song", !invalidSong.like());


        playlist.add(song3);

        check("Reject song when full", !playlist.add(shortest));

        check("Move song up", playlist.moveUp(1));

        check("Correct order after moving",
                playlist.get(0) == song2);

        song1.play();

        check("Most played song", playlist.mostPlayed() == song1);

        check("Remove song", playlist.remove(1) == song1);

        check("Count after removal", playlist.getCount() == 2);

        check("Shift after removal", playlist.get(1) == song3);


        Song[] copy = playlist.getSongs();

        check("Copy has correct length",
                copy.length == playlist.getCount());

        check("Copy contains same song object",
                copy[0] == playlist.get(0));

        copy[0] = null;

        check("Original playlist is unchanged",
                playlist.get(0) == song2);


        Playlist empty = new Playlist("Empty", 5);

        check("Empty playlist most played",
                empty.mostPlayed() == null);

        check("Empty playlist duration",
                empty.totalSeconds() == 0);


        System.out.println("\n--- TEST RESULTS ---");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total: " + (passed + failed));
    }
}