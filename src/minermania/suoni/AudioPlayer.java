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
            //Mi salvo il path dell'audio
            checkAudioPathName = audioPathName;
            audioFile = new File(audioPathName);
            //Apro l'InputStream
            ais = AudioSystem.getAudioInputStream(audioFile);
            dataLineInfo = new DataLine.Info(Clip.class, ais.getFormat());
            audioClip = (Clip) AudioSystem.getLine(dataLineInfo);
            //Apro il file sullo stream
            audioClip.open(ais);
            //Imposto l'inizio dell'audio nel frame 0
            audioClip.setFramePosition(0);
            //Riproduco l'audio
            audioClip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {

        }
    }//End class

    //Funzione per chiudere il file e lo stream audio
    public void stop() {
        //running == true se ancora è in riproduzione
        boolean running = audioClip.isRunning();

        //Controllo se sto riproducendo l'audio di una bomba
        if (checkAudioPathName.equals(Bomba.AUDIOPATHNAME) || checkAudioPathName.equals(Bomba.AUDIOESPLOSIONEPATHNAME)) {
            running = false; //Voglio che finisce prima (i file durano più di 2 secondi)
        }

        if (audioClip != null && !running) {
            audioClip.setFramePosition(0);
            //Fermo la riproduzione dell'audio
            audioClip.stop();
            audioClip.flush();
            try {
                //Chiudo lo stream
                ais.close();
            } catch (IOException ex) {
                Logger.getLogger(AudioPlayer.class.getName()).log(Level.SEVERE, null, ex);
            }
            dispose();
        }
    }//End method stop()

    private void dispose() {
        try {
            //Chiudo il file audio
            audioClip.close();
        } finally {
            audioClip = null;
        }
    }//end method dispose()

} // end class
