package minermania.grafica;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Dimension;
import javax.swing.JFrame;

public class MainGUI extends JFrame {
    
    public MainGUI(){
        super("MinerMania");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setPreferredSize(new Dimension(800, 800));
        
        Container contPane = getContentPane();
        contPane.setLayout(new BorderLayout()); //Bisogna decidere il layout
        
        pack();
    }// end constructor
    
    public void startGUI(){
       javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run () {
                new MainGUI().setVisible(true);
            }
        }); 
    }//end method startGUI()
    
}//end class
