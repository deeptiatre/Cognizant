interface Playable {
    void play();
}

class Guitar implements Playable {
    @Override
    public void play() {
        System.out.println("Playing Guitar: Strumming cords...");
    }
}

class Piano implements Playable {
    @Override
    public void play() {
        System.out.println("Playing Piano: Pressing keys...");
    }
}

public class Ques19 {
    public static void main(String[] args) {
        Playable guitar = new Guitar();
        Playable piano = new Piano();
        
        guitar.play();
        piano.play();
    }
}
