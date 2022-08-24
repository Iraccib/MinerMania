package minermania.sounds;

import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.sound.sampled.*;
import minermania.events.PopUp;
import static minermania.graphics.Homepage.MINIMUM_VOLUME;
import minermania.placeables.elements.Bomb;

public class AudioPlayer {
    
    //Attributi:

    private Clip audioClip;
    private AudioInputStream ais;
    private File audioFile;
    private DataLine.Info dataLineInfo;
    private String checkAudioPathName;
    private FloatControl gainControl;
    private float currentVolume = 0;
    
    //Metodi:

    //Costruttore classe AudioPlayer per riprodurre un file audio .wav, prende in ingresso il pathName
    public AudioPlayer(String audioPathName) {
        try {
            //Mi salvo il path dell'audio
            checkAudioPathName = audioPathName;
            //Recupero il file audio
            audioFile = new File(audioPathName);
            //Apro l'InputStream
            ais = AudioSystem.getAudioInputStream(audioFile);
            dataLineInfo = new DataLine.Info(Clip.class, ais.getFormat());
            audioClip = (Clip) AudioSystem.getLine(dataLineInfo);
            //Apro il file sullo stream
            audioClip.open(ais);
            //Imposto l'inizio dell'audio nel frame 0
            audioClip.setFramePosition(0);

            //Prendo il controllo su gain master
            gainControl = (FloatControl) audioClip.getControl(FloatControl.Type.MASTER_GAIN);
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
            new PopUp().showPopUpException("Si è verificato un errore nella riproduzione degli effetti audio.\nSi prega di contattare gli sviluppatori");
        }
    }//end class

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
        
        //Controllo l'integrità di audioClip e se la traccia è finita
        if (audioClip != null && !running) {
            //Imposto la clip nel frame 0
            audioClip.setFramePosition(0);
            //Fermo la riproduzione dell'audio
            audioClip.stop();
            audioClip.flush();
            try {
                //Chiudo lo stream
                ais.close();
            } catch (IOException ex) {
                new PopUp().showPopUpException("Si è verificato un errore nella riproduzione delle tracce audio.\nSi prega di contattare gli sviluppatori");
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
        //L'audio essendo logaritmico va da una scala da -80 a 6
        //Controllo se arrivo al valore minimo della JSliderBar
        if (currentVolume == MINIMUM_VOLUME) {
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
            new PopUp().showPopUpException("Si è verificato un errore nella riproduzione delle tracce audio.\nSi prega di contattare gli sviluppatori");
        }
        dispose();
    }
    //--------------------------------------------------------------------------

} // end class
