package minermania.suoni;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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
import javax.swing.Timer;
import minermania.oggettiPosizionabili.elementi.Bomba;

public class AudioPlayer {

    private Clip audioClip;
    private AudioInputStream ais;
    private File audioFile;
    private DataLine.Info dataLineInfo;
    private String checkAudioPathName;

    //Costruttore classe AudioPlayer per riprodurre un file audio .wav, prende in ingresso il pathName
    public AudioPlayer(String audioPathName) {
        try {
            checkAudioPathName = audioPathName;
            audioFile = new File(audioPathName);
            ais = AudioSystem.getAudioInputStream(audioFile);
            dataLineInfo = new DataLine.Info(Clip.class, ais.getFormat());
            audioClip = (Clip) AudioSystem.getLine(dataLineInfo);
            audioClip.open(ais);
            audioClip.setFramePosition(0);
            audioClip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {

        }
    }

    public void stop() {
        boolean running = audioClip.isRunning();

        if (checkAudioPathName.equals(Bomba.AUDIOPATHNAME) || checkAudioPathName.equals(Bomba.AUDIOESPLOSIONEPATHNAME)) {
            running = false; //Voglio che finisce prima
            
        }

        if (audioClip != null && !running) {
            audioClip.setFramePosition(0);
            audioClip.stop();
            audioClip.flush();
            try {
                ais.close();
            } catch (IOException ex) {
                Logger.getLogger(AudioPlayer.class.getName()).log(Level.SEVERE, null, ex);
            }
            dispose();
        }
    }

    private void dispose() {
        try {
            audioClip.close();

        } finally {
            audioClip = null;
        }
    }

} // end class
