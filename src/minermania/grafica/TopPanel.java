package minermania.grafica;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;

public class TopPanel extends JPanel{
    
    private JProgressBar durezza = new JProgressBar(0, 100);
    private JProgressBar carburante = new JProgressBar(0, 100);
    
    private final String PIETRA = "Pietra: ";
    private final String ORO = "Oro: ";
    private final String DIAMANTE = "Diamante: ";
    
    private JLabel pietra = new JLabel(PIETRA + "0");
    private JLabel oro = new JLabel(ORO + "0");
    private JLabel diamante = new JLabel(DIAMANTE + "0");
    
    public TopPanel(){
        add(durezza);
        add(carburante);
        add(pietra);
        add(oro);
        add(diamante);
    }
    
    public void setCarburanteMax(int carburanteMax){
        carburante.setMaximum(carburanteMax);
    }
    
    public void updateCarburante(int carburante){
        this.carburante.setValue(carburante);
    }
    
    public void setDurezza(int durezza, int durezzaMax){
        this.durezza.setMaximum(durezzaMax);
        this.durezza.setValue(durezza);
    }
    
    public void setPietra(int pietra){
        this.pietra.setText(PIETRA + pietra);
    }
    
    public void setOro(int oro){
        this.oro.setText(ORO + oro);
    }
    
    public void setDiamante(int diamante){
        this.diamante.setText(DIAMANTE + diamante);
    }
    
}
