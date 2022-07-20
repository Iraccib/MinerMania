package minermania.suoni;

import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class AudioPlayer {

    //Costruttore classe AudioPlayer per riprodurre un file audio .wav, prende in ingresso il pathName
    public AudioPlayer(String audioPathName) {
        try {
            File audioFile = new File(audioPathName);
            AudioInputStream ais = AudioSystem.getAudioInputStream(audioFile);
            DataLine.Info dataLineInfo = new DataLine.Info(Clip.class, ais.getFormat());
            Clip audioClip = (Clip) AudioSystem.getLine(dataLineInfo);
            audioClip.open(ais);
            audioClip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {

        }
    }

    //Va sistemato
    /*
    public void stop(){
        try {
            audioClip.close();
            ais.close();
        } catch (IOException ex) {
        }
    }
    */

} // end class
