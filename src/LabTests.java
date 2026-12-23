public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String testName, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + testName);
        } else {
            failed++;
            System.out.println("FAIL: " + testName);
        }
    }

    public static void main(String[] args) {
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Song a = new Song("A", aru, 185);
        Song b = new Song("B", aru, 100);
        Playlist p = new Playlist("happy core", 2);
        p.add(a);
        p.add(b);

        check("artist toString", "Aru Nova (pop, since 2018)".equals(aru.toString()));
        check("duration of 185 is 3:05", "3:05".equals(a.duration()));
        check("totalSeconds is 285", p.totalSeconds() == 285);
        check("year 1900 is kept", new Artist("X", "pop", 1900).getDebutYear() == 1900);
        check("seconds 3601 becomes 0", new Song("X", aru, 3601).getSeconds() == 0);
        check("mostPlayed on a tie is the first", p.mostPlayed() == a);
        check("blank name is unknown", "Unknown artist".equals(new Artist("  ", "pop", 2018).getName()));
        check("like without a play is false", !a.like());
        check("get(-1) is null", p.get(-1) == null);
        Song[] copy = p.getSongs();
        copy[0] = null;
        check("changing the copy is safe", p.get(0) == a);

        System.out.println("\nPassed: " + passed + ", failed: " + failed);
    }
}
