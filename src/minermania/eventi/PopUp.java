package minermania.eventi;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import minermania.oggettiPosizionabili.elementi.Diamante;
import minermania.oggettiPosizionabili.elementi.Pietra;

public class PopUp {

    public int showPopUp(String message, String titolo, int tipologia, Icon icon, Object choices[], Object defaultChoice) {
        return JOptionPane.showOptionDialog(null, message, titolo, tipologia, JOptionPane.QUESTION_MESSAGE, icon, choices, defaultChoice);
    }

    public void showPopUpErrorMessage(String message, String titolo, Icon icon) {
        JOptionPane.showMessageDialog(null, message, titolo, JOptionPane.ERROR_MESSAGE, icon);
    }

    public ImageIcon setIconPopUp(String path) {
        return new ImageIcon(EventoTastiera.class.getResource("../grafica/texture/icone/" + path));
    }

    public int showPopUpPietreInsertValue(Icon icona) {
        Object message = "Tasso cambiamento 1 Pietra -> " + Pietra.VALORE + " Moneta \n Quante pietre vuoi convertire in monete?";
        Object initialSelectionValue = 1;
        return Integer.parseInt((String) JOptionPane.showInputDialog(null, message, "Shop", JOptionPane.QUESTION_MESSAGE, icona, null, initialSelectionValue));
    }

    public int showPopUpDiamantiInsertValue(Icon icona) {
        Object message = "Tasso cambiamento 1 Diamante -> " + Diamante.VALORE + " Monete \n Quanti diamanti vuoi convertire in monete?";
        Object initialSelectionValue = 1;
        return Integer.parseInt((String) JOptionPane.showInputDialog(null, message, "Shop", JOptionPane.QUESTION_MESSAGE, icona, null, initialSelectionValue));
    }

}
