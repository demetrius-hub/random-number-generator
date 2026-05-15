import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class PlayingSounds {
    public static void play(String getPath) throws LineUnavailableException, UnsupportedAudioFileException, IOException {
        File soundFile = new File("C:\\JavaProd\\RandomNumberGenerator\\sounds\\" + getPath + ".wav");
        AudioInputStream ais = AudioSystem.getAudioInputStream(soundFile);
        Clip clip = AudioSystem.getClip();
        clip.open(ais);
        clip.start();
    }
}
