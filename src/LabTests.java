public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        Artist a = new Artist("Aru Nova", "pop", 2018);
        check("artist valid fields & isActiveIn",
                a.getName().equals("Aru Nova")
                        && a.getGenre().equals("pop")
                        && a.getDebutYear() == 2018
                        && a.isActiveIn(2025)
                        && !a.isActiveIn(2010));

        Song s = new Song("Track", a, 185);
        s.play();
        s.play();
        check("song duration, play, like limit & likeRate",
                s.duration().equals("3:05")
                        && s.like()
                        && s.like()
                        && !s.like()
                        && Math.abs(s.likeRate() - 1.0) < 0.0001);

        Playlist p = new Playlist("Mix", 5);
        check("playlist add, moveUp, remove without gaps",
                p.add(s)
                        && p.add(new Song("Second", a, 120))
                        && p.moveUp(1)
                        && p.get(0).getTitle().equals("Second")
                        && p.remove(0) != null
                        && p.getCount() == 1
                        && p.get(0).getTitle().equals("Track"));
        Artist edgeYear = new Artist("Edge", "rock", 1900);
        check("debutYear 1900 is valid boundary", edgeYear.getDebutYear() == 1900);

        Playlist capLow = new Playlist("Low", 0);
        Playlist capHigh = new Playlist("High", 500);
        check("playlist capacity clamped to 1..100",
                capLow.getCapacity() == 1 && capHigh.getCapacity() == 100);

        Song edgeSong = new Song("EdgeSong", a, 3600);
        check("seconds 3600 is valid boundary", edgeSong.getSeconds() == 3600);

        // Проверка копии из getSongs()
        Playlist copyTest = new Playlist("Copy", 3);
        copyTest.add(s);
        Song[] snapshot = copyTest.getSongs();
        snapshot[0] = null;
        check("getSongs returns a copy",
                snapshot.length == 1 && copyTest.get(0) == s);

        Artist badArtist = new Artist("  ", null, 2050);
        check("invalid artist defaults",
                badArtist.getName().equals("Unknown artist")
                        && badArtist.getGenre().equals("other")
                        && badArtist.getDebutYear() == 0
                        && !badArtist.isActiveIn(2026));

        Song badSong = new Song("", null, -10);
        check("invalid song defaults & unknown artist",
                badSong.getTitle().equals("Untitled")
                        && badSong.getArtist().getName().equals("Unknown artist")
                        && badSong.getSeconds() == 0
                        && badSong.duration().equals("-:--")
                        && badSong.likeRate() == 0.0);

        Playlist dupTest = new Playlist("Dup", 2);
        check("playlist rejects null and duplicate == song",
                !dupTest.add(null)
                        && dupTest.add(s)
                        && !dupTest.add(s)
                        && dupTest.mostPlayed() == s);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}