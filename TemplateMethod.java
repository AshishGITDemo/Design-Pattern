// Abstract Class
abstract class Game {

    // template method
    public final void play() {
        initialize();
        startPlay();
        endPlay();
    }

    abstract void initialize();
    abstract void startPlay();
    abstract void endPlay();
}

// Concrete Class 1
class Cricket extends Game {

    void initialize() {
        System.out.println("Cricket Game Initialized! Start playing.");
    }

    void startPlay() {
        System.out.println("Cricket Game Started. Enjoy the game!");
    }

    void endPlay() {
        System.out.println("Cricket Game Finished!");
    }
}

// Concrete Class 2
class Football extends Game {

    void initialize() {
        System.out.println("Football Game Initialized! Start playing.");
    }

    void startPlay() {
        System.out.println("Football Game Started. Enjoy the game!");
    }

    void endPlay() {
        System.out.println("Football Game Finished!");
    }
}

// Main Class (same as file name)
public class TemplateMethod {

    public static void main(String[] args) {

        Game game1 = new Cricket();
        game1.play();
        System.out.println();

        Game game2 = new Football();
        game2.play();
    }
}
