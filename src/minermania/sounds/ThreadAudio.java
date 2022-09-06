package minermania.sounds;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;
import java.sql.Timestamp;
import minermania.graphics.Homepage;

public class ThreadAudio extends Thread implements ActionListener {

    //Attributi:
    public static final String PATH_FOLDERCLIP = "./src/minermania/sounds/clip/";
    private String audioPathName;
    private AudioPlayer audioPlayer;

    private Timer timerSounds;

    //Metodi:
    public ThreadAudio(String audioName, int soundLength) {
        //Assegno un nome al Thread del tipo: "Thread Audio 2022-12-31 11:01:13.984"
        String timestamp = new Timestamp(System.currentTimeMillis()).toString();
        this.setName("Thread Audio " + timestamp);
        //Salvo ed inizializzo gli attributi
        this.audioPathName = PATH_FOLDERCLIP + audioName;
        timerSounds = new Timer(soundLength, this);
    }//end constructor

    @Override
    public void run() { //Metodo richiamato con il .start() del thread
        audioPlayer = new AudioPlayer(audioPathName);
    d    audioPlayer.setVolume(Homepage.getVolumeEffetti());
        audioPlayer.start();
        timerSounds.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //Stoppo l'audio in riproduzione
        audioPlayer.stop();
        timerSounds.stop();
    }

    public void setAudioPlayer() {
        audioPlayer = new AudioPlayer(audioPathName);
    }

    public void audioLoop(float volume) {
        audioPlayer.setVolume(volume);
        audioPlayer.loop();
    }

    public void setAudioVolume(float volume) {
        audioPlayer.setVolume(volume);
    }

    public void audioEffectsStop() {
        audioPlayer.audioLoopStop();
    }
}//end class
