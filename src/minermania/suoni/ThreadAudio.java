package minermania.suoni;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;
import minermania.oggettiPosizionabili.elementi.Bomba;

import java.sql.Timestamp;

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
        timerSuoni.start();
    }

    public void actionPerformed(ActionEvent e) {
        //Stoppo l'audio in riproduzione
        audioPlayer.stop();
        timerSuoni.stop();
    }

}
