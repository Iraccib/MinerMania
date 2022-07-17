package minermania.grafica;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import minermania.eventi.EventoTastiera;
import minermania.gestioneMatrice.Matrice;

public class MainGUI extends JFrame {
    
    //Contiene la tela in cui andrà disegnata la matrice
    private DrawingPanel drawingPanel = new DrawingPanel(); 
    
    //Costruttore inizializza la GUI
    public MainGUI(Matrice matrice){
        super("MinerMania");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //setPreferredSize(new Dimension(1000, 810));
        setResizable(false);
        
        Container contPane = getContentPane();
        contPane.setLayout(new BoxLayout(contPane, 1)); //Bisogna decidere il layout
        
        drawingPanel.setBackground(Color.DARK_GRAY);
        drawingPanel.setPreferredSize(new Dimension(DrawingPanel.WIDTH, DrawingPanel.HEIGHT));
        
        contPane.add(drawingPanel);
        
        EventoTastiera tasto = new EventoTastiera(matrice,this);
        addKeyListener(tasto);
        
        pack();
        
        setVisible(true);
    }// end constructor
    
    //Metodo per aggiornare la GUI
    public void updateGUI(Matrice matrice){
        drawingPanel.setMatrice(matrice);
        drawingPanel.repaint();
    }
    
}//end class
