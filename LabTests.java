public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            System.out.println("[PASS] " + name);
            passed++;
        } else {
            System.out.println("[FAIL] " + name);
            failed++;
        }
    }

    public static void main(String[] args) {
        Artist a = new Artist("Aru Nova", "pop", 2018);
        Song s1 = new Song("Track 1", a, 185);
        Song s2 = new Song("Track 2", a, 120);

        check("Normal: Artist isActiveIn valid year", a.isActiveIn(2020));
        check("Normal: Song duration formatting", s1.duration().equals("3:05"));

        s1.play();
        s1.play();
        boolean likedFirst = s1.like();
        check("Normal: likeRate as double", likedFirst && s1.likeRate() == 0.5);

        Playlist p = new Playlist("Mix", 3);
        p.add(s1);
        p.add(s2);
        check("Normal: moveUp swaps songs", p.moveUp(1) && p.get(0) == s2 && p.get(1) == s1);
        check("Normal: mostPlayed returns highest plays", p.mostPlayed() == s1);

        Artist minYear = new Artist("Old", "jazz", 1900);
        Artist maxYear = new Artist("New", "rock", 2026);
        check("Boundary: debutYear 1900 and 2026 kept", minYear.getDebutYear() == 1900 && maxYear.getDebutYear() == 2026);

        Song maxLen = new Song("Long", a, 3600);
        check("Boundary: song seconds 3600 kept", maxLen.getSeconds() == 3600 && maxLen.duration().equals("60:00"));

        Playlist tiny = new Playlist("Tiny", 0);
        Playlist huge = new Playlist("Huge", 500);
        check("Boundary: playlist capacity clamped to 1..100", tiny.getCapacity() == 1 && huge.getCapacity() == 100);

        Artist invalidArtist = new Artist("   ", "", 2030);
        check("Invalid: blank artist name/genre and bad year",
                invalidArtist.getName().equals("Unknown artist")
                        && invalidArtist.getGenre().equals("other")
                        && invalidArtist.getDebutYear() == 0
                        && !invalidArtist.isActiveIn(2025));

        Song invalidSong = new Song(null, null, -10);
        check("Invalid: null song title/artist and negative seconds",
                invalidSong.getTitle().equals("Untitled")
                        && invalidSong.getArtist().getName().equals("Unknown artist")
                        && invalidSong.duration().equals("-:--")
                        && invalidSong.likeRate() == 0.0);

        check("Invalid: like without enough plays returns false", !invalidSong.like());
        check("Invalid: duplicate add returns false", !p.add(s1));
        check("Invalid: remove bad index returns null", p.remove(-1) == null && p.remove(99) == null);

        Song[] copy = p.getSongs();
        copy[0] = null;
        check("Copy: modifying getSongs() does not change playlist", p.get(0) == s2);

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}