package minermania.sounds;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;

import java.sql.Timestamp;
import minermania.graphics.Homepage;

public class ThreadAudio extends Thread implements ActionListener {

    private String audioPathName;
    private AudioPlayer audioPlayer;

    private Timer timerSounds;

    public ThreadAudio(String audioPathName, int soundLength) {
        String timestamp = new Timestamp(System.currentTimeMillis()).toString();
        this.setName("Thread Audio " + timestamp);
        this.audioPathName = audioPathName;
        timerSounds = new Timer(soundLength, this);
    }

    @Override
    public void run() { //Metodo richiamato con il .start()
        audioPlayer = new AudioPlayer(audioPathName);
        audioPlayer.setVolume(Homepage.getVolume());
        audioPlayer.start();
        timerSounds.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //Stoppo l'audio in riproduzione
        audioPlayer.stop();
        timerSounds.stop();
    }
    //--------------------------------------------------------------------------
    //Metodi per testare l'audio nella schermata options
    public void setTestAudio(){
        audioPlayer = new AudioPlayer(audioPathName);
    }
    
    public void testAudioLoop(){
        audioPlayer.setVolume(Homepage.getVolume());
        audioPlayer.loop();
    }
    
    public void testAudioStop(){
        audioPlayer.testAudioStop();
    }
    //--------------------------------------------------------------------------
}//end class
