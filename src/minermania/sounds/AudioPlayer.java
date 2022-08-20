package minermania.sounds;

import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import minermania.placeables.elements.Bomb;

public class AudioPlayer {

    private Clip audioClip;
    private AudioInputStream ais;
    private File audioFile;
    private DataLine.Info dataLineInfo;
    private String checkAudioPathName;
    private FloatControl gainControl;
    private float previousVolume = 0;
    private float currentVolume = 0;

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

            gainControl = (FloatControl) audioClip.getControl(FloatControl.Type.MASTER_GAIN);

        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
            //TODO
        }
    }//End class

    //Riproduco l'audio
    public void start() {
        audioClip.start();
    }

    //Funzione per chiudere il file e lo stream audio
    public void stop() {
        //running == true se ancora è in riproduzione
        boolean running = audioClip.isRunning();

        //Controllo se sto riproducendo l'audio di una bomba
        if (checkAudioPathName.equals(Bomb.AUDIOPATHNAME) || checkAudioPathName.equals(Bomb.AUDIOEXPLOSIONPATHNAME)) {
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

    //Imposta il volume
    public void setVolume(float volume) {
        currentVolume = volume;
        if (currentVolume == -40) {
            currentVolume = -80; //muto l'audio
        }
        gainControl.setValue(currentVolume);
    }

    //--------------------------------------------------------------------------
    //Metodi per testare l'audio nella schermata options
    
    //Manda il loop la clip audio
    public void loop() {
        audioClip.loop(Clip.LOOP_CONTINUOUSLY);
    }

    void testAudioStop() {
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
    //--------------------------------------------------------------------------

} // end class
