public class Main {
    public static void main(String[] args) {
        Artist artist1 = new Artist("Aru Nova", "pop", 2018);
        Artist artist2 = new Artist("Darkhan J", "indie", 2015);
        Song s1 = new Song("Night Lights", artist1, 185);
        Song s2 = new Song("Steppe Breeze", artist1, 210);
        Song s3 = new Song("City Rain", artist2, 240);
        Song s4 = new Song("Yelnur", artist2, 165);

        Artist badArtist = new Artist("   ", null, 1850);
        Song badSong = new Song("", null, 5000);
        System.out.println("=== Invalid Objects ===");
        System.out.println("Invalid artist: " + badArtist);
        System.out.println("Invalid song: " + badSong);
        Playlist p1 = new Playlist("Morning Drive", 5);
        Playlist p2 = new Playlist("Favorites", 5);
        p1.add(s1);
        p1.add(s2);
        p1.add(s3);
        p2.add(s1);
        p2.add(s4);
        p1.playAll();
        p1.playAll();
        p2.playAll();

        s1.like();
        s1.like();
        s2.like();
        s4.like();

        System.out.println("\n=== Reports ===");
        p1.printReport();
        System.out.println();
        p2.printReport();

        System.out.println("\n=== Shared Song Proof ===");
        System.out.println("Plays in p1: " + p1.get(0).getPlays());
        System.out.println("Plays in p2: " + p2.get(0).getPlays());
        System.out.println("Same object (==): " + (p1.get(0) == p2.get(0)));
        System.out.println("\n=== Operations (moveUp, remove, mostPlayed) ===");
        System.out.println("Most played in p1: " + p1.mostPlayed());
        boolean moved = p1.moveUp(2);
        System.out.println("moveUp(2) result: " + moved);
        Song removed = p1.remove(1);
        System.out.println("Removed song at index 1: " + removed);
        p1.printReport();

        System.out.println("\n=== Copy Proof ===");
        Song[] copy = p1.getSongs();
        copy[0] = null;
        System.out.println("copy[0] set to null. p1.get(0) is still: " + p1.get(0));
    }
}