package minermania.grafica;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Dimension;
import javax.swing.JFrame;
import minermania.gestioneMatrice.Matrice;

public class MainGUI extends JFrame {
    
    private DrawingPanel drawingPanel = new DrawingPanel(); 
    
    public MainGUI(){
        super("MinerMania");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setPreferredSize(new Dimension(1000, 800));
        setResizable(false);
        
        Container contPane = getContentPane();
        contPane.setLayout(new BorderLayout()); //Bisogna decidere il layout
        
        contPane.add(drawingPanel);
        
        pack();
        
        setVisible(true);
    }// end constructor
    
    /*
    public void startGUI(){
       javax.swing.SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run () {
                new MainGUI().
            }
        }); 
    }//end method startGUI()
    */
    
    public void updateGUI(Matrice matrice){
        drawingPanel.setMatrice(matrice);
        drawingPanel.repaint();
    }
    
}//end class
