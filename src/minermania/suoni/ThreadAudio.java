package minermania.suoni;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;

import java.sql.Timestamp;
import minermania.grafica.Homepage;

public class ThreadAudio extends Thread implements ActionListener {

    private String audioPathName;
    private AudioPlayer audioPlayer;

    private Timer timerSuoni;

    public ThreadAudio(String audioPathName, int durataSuono) {
        String timestamp = new Timestamp(System.currentTimeMillis()).toString();
        this.setName("Thread Audio " + timestamp);
        this.audioPathName = audioPathName;
        timerSuoni = new Timer(durataSuono, this);
    }

    @Override
    public void run() { //Metodo richiamato con il .start()
        audioPlayer = new AudioPlayer(audioPathName);
        audioPlayer.setVolume(Homepage.getVolume());
        audioPlayer.start();
        System.out.println(Homepage.getVolume());
        timerSuoni.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //Stoppo l'audio in riproduzione
        audioPlayer.stop();
        timerSuoni.stop();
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
