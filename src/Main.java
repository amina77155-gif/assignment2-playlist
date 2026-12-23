public class Main {
    public static void main(String[] args) {

        Artist artist1 = new Artist("Adele", "pop", 2006);
        Artist artist2 = new Artist("Billie", "pop", 2015);

        Song song1 = new Song("Rolling in the Deep", artist1, 228);
        Song song2 = new Song("Wildflower", artist2, 262);
        Song song3 = new Song("Skyfall", artist1, 289);
        Song song4 = new Song("Bittersuite", artist2, 299);
        Song song5 = new Song("Amina", artist1, 212);

        Artist invalidArtist = new Artist(null, "", 1800);
        Song invalidSong = new Song(null, null, -50);

        System.out.println("Invalid artist: " + invalidArtist);
        System.out.println("Invalid song: " + invalidSong);

        Playlist playlist1 = new Playlist("Favorites", 10);
        Playlist playlist2 = new Playlist("Daily Mix", 5);

        playlist1.add(song1);
        playlist1.add(song2);
        playlist1.add(song3);
        playlist1.add(song5);

        playlist2.add(song1);
        playlist2.add(song4);

        playlist1.playAll();
        playlist1.playAll();
        playlist2.playAll();

        song1.like();
        song1.like();
        song2.like();
        song4.like();

        System.out.println("\nPlaylist 1:");
        playlist1.printReport();

        System.out.println("\nPlaylist 2:");
        playlist2.printReport();

        System.out.println("\nShared song demonstration:");
        System.out.println(playlist1.get(0).getPlays());
        System.out.println(playlist2.get(0).getPlays());

        System.out.println("\nAfter moveUp:");
        playlist1.moveUp(1);
        playlist1.printReport();

        System.out.println("\nRemoved song:");
        System.out.println(playlist1.remove(2));

        System.out.println("\nMost played song:");
        System.out.println(playlist1.mostPlayed());

        Song[] copy = playlist1.getSongs();

        copy[0] = null;

        System.out.println("\nFirst song in the copied array:");
        System.out.println(copy[0]);

        System.out.println("\nFirst song in the original playlist:");
        System.out.println(playlist1.get(0));

        System.out.println("\nFinal playlist:");
        playlist1.printReport();
    }
}