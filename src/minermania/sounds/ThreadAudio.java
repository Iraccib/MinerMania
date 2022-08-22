package minermania.sounds;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;
import java.sql.Timestamp;
import minermania.graphics.Homepage;

public class ThreadAudio extends Thread implements ActionListener {

    //Attributi:
    private String audioPathName;
    private AudioPlayer audioPlayer;

    private Timer timerSounds;
    
    //Metodi:
    public ThreadAudio(String audioPathName, int soundLength) {
        //Assegno un nome al Thread del tipo: "Thread Audio 2022-12-31 11:01:13.984"
        String timestamp = new Timestamp(System.currentTimeMillis()).toString();
        this.setName("Thread Audio " + timestamp);
        //Salvo ed inizializzo gli attributi
        this.audioPathName = audioPathName;
        timerSounds = new Timer(soundLength, this);
    }//end constructor

    @Override
    public void run() { //Metodo richiamato con il .start() del thread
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
    public void setTestAudio() {
        audioPlayer = new AudioPlayer(audioPathName);
    }

    public void testAudioLoop() {
        audioPlayer.setVolume(Homepage.getVolume());
        audioPlayer.loop();
    }

    public void testAudioStop() {
        audioPlayer.testAudioStop();
    }
    //--------------------------------------------------------------------------
}//end class
