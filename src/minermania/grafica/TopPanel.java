package minermania.grafica;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;

public class TopPanel extends JPanel{
    
    private JProgressBar durezza = new JProgressBar(0, 100);
    private JProgressBar carburante = new JProgressBar(0, 100);
    
    private final String PIETRE = "Pietre: ";
    private final String MONETE = "Monete: ";
    private final String DIAMANTI = "Diamanti: ";
    
    private JLabel pietre = new JLabel(PIETRE + "0");
    private JLabel monete = new JLabel(MONETE + "0");
    private JLabel diamanti = new JLabel(DIAMANTI + "0");
    
    public TopPanel(){
        add(durezza);
        add(carburante);
        add(pietre);
        add(monete);
        add(diamanti);
    }
    
    public void updateCarburante(int carburante, int carburanteMax){
        this.carburante.setMaximum(carburanteMax);
        this.carburante.setValue(carburante);
    }
    
    public void updateDurezza(int durezza, int durezzaMax){
        this.durezza.setMaximum(durezzaMax);
        this.durezza.setValue(durezza);
    }
    
    public void updateInventario(int pietre, int monete, int diamanti){
        this.pietre.setText(PIETRE + pietre);
        this.monete.setText(MONETE + monete);
        this.diamanti.setText(DIAMANTI + diamanti);
    }
    
}
