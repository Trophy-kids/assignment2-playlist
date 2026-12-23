public class Main {
    public static void main(String[] args) {
        Artist artist1 = new Artist("Aru Nova", "pop", 2018);
        Artist artist2 = new Artist("Midnight Echo", "synthwave", 2021);
        Artist invalidArtist = new Artist("   ", "", 1500);

        System.out.println("Invalid artist: " + invalidArtist);

        Song s1 = new Song("Neon Sky", artist1, 210);
        Song s2 = new Song("Glass Rain", artist1, 185);
        Song s3 = new Song("YourName Anthem", artist2, 240);
        Song s4 = new Song("Night Drive", artist2, 195);
        Song invalidSong = new Song("", null, 99999);

        System.out.println("Invalid song: " + invalidSong);

        Playlist p1 = new Playlist("Morning Mix", 10);
        Playlist p2 = new Playlist("Shared Vibes", 5);

        p1.add(s1);
        p1.add(s2);
        p1.add(s3);
        p1.add(s4);

        // Общая песня s2 в обоих плейлистах
        p2.add(s2);
        p2.add(s1);

        p1.playAll();
        p1.playAll();
        p1.playAll();

        s1.like();
        s2.like();
        s3.like();

        System.out.println("=== Playlist 1 before moveUp/remove ===");
        p1.printReport();

        p1.moveUp(2);
        Song removed = p1.remove(3);
        System.out.println("Removed from p1: " + removed);

        System.out.println("=== Playlist 1 after moveUp/remove ===");
        p1.printReport();

        System.out.println("=== Playlist 2 ===");
        p2.printReport();

        System.out.println("Shared song plays in p1: " + p1.get(1).getPlays()
                + ", in p2: " + p2.get(0).getPlays());
        System.out.println("Most played in p1: " + p1.mostPlayed());

        // Доказательство, что getSongs() возвращает копию массива
        Song[] copy = p1.getSongs();
        int realCountBefore = p1.getCount();
        copy[0] = null;
        System.out.println("After modifying getSongs()[0] = null -> p1.get(0) is still: "
                + p1.get(0) + ", count=" + p1.getCount() + " (was " + realCountBefore + ")");
    }
}