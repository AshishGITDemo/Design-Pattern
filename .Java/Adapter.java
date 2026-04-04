// Target Interface
interface MediaPlayer {
    void play(String audioType, String fileName);
}

// Adaptee (Existing Class)
class AdvancedMediaPlayer {
    public void playMp4(String fileName) {
        System.out.println("Playing mp4 file: " + fileName);
    }
}

// Adapter Class
class MediaAdapter implements MediaPlayer {

    private AdvancedMediaPlayer advancedPlayer = new AdvancedMediaPlayer();

    public void play(String audioType, String fileName) {

        if(audioType.equalsIgnoreCase("mp4")) {
            advancedPlayer.playMp4(fileName);
        } else {
            System.out.println("Format not supported");
        }
    }
}

// Client Class
class AudioPlayer implements MediaPlayer {

    MediaAdapter adapter;

    public void play(String audioType, String fileName) {

        if(audioType.equalsIgnoreCase("mp3")) {
            System.out.println("Playing mp3 file: " + fileName);
        }
        else if(audioType.equalsIgnoreCase("mp4")) {
            adapter = new MediaAdapter();
            adapter.play(audioType, fileName);
        }
        else {
            System.out.println("Invalid media type");
        }
    }
}

// Main Class (same as file name)
public class Adapter {

    public static void main(String[] args) {

        AudioPlayer player = new AudioPlayer();

        player.play("mp3", "song.mp3");
        player.play("mp4", "video.mp4");
        player.play("avi", "movie.avi");
    }
}