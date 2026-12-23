public class Main {
    public static void main(String[] args) {
        System.out.println("=== Artists and songs ===");
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Artist dala = new Artist("Dala Band", "rock", 2005);
        Song lights = new Song("City Lights", aru, 185);
        Song rain = new Song("Summer Rain", aru, 214);
        Song steppe = new Song("Steppe Wind", dala, 247);
        Song eee = new Song("Zhansultan Abdugaliyev", dala, 200);
        System.out.println(aru);
        System.out.println(dala);
        System.out.println(lights);
        System.out.println(rain);
        System.out.println(steppe);
        System.out.println(eee);
        System.out.println("Same artist object: " + (lights.getArtist() == rain.getArtist()));

        System.out.println("\n Invalid input");
        Artist badArtist = new Artist("  ", null, 1500);
        Song badSong = new Song(null, null, -5);
        System.out.println(badArtist);
        System.out.println(badSong);

        System.out.println("\n=== Two playlists ===");
        Playlist happy = new Playlist("happy core", 5);
        happy.add(lights);
        happy.add(rain);
        happy.add(steppe);
        happy.add(eee);
        Playlist study = new Playlist("Study timee", 3);
        study.add(lights);

        happy.playAll();
        happy.playAll();
        study.playAll();
        lights.like();
        lights.like();
        eee.like();
        happy.printReport();
        study.printReport();

        System.out.println("\n=== The shared song has the same plays ===");
        System.out.println("Plays in happy core: " + happy.get(0).getPlays());
        System.out.println("Plays in Study timee: " + study.get(0).getPlays());
        System.out.println("Same song object: " + (happy.get(0) == study.get(0)));

        System.out.println("\n=== mostPlayed, moveUp, remove ===");
        System.out.println("Most played: " + happy.mostPlayed());
        System.out.println("moveUp(2): " + happy.moveUp(2));
        System.out.println("Removed: " + happy.remove(0));
        happy.printReport();

        System.out.println("\n=== getSongs() returns a copy ===");
        Song[] copy = happy.getSongs();
        copy[0] = null;
        System.out.println("Copy, cell 0: " + copy[0]);
        System.out.println("Playlist, song 0: " + happy.get(0));
    }
}
