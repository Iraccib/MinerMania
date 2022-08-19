package minermania.grafica;

import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.Timer;
import minermania.gestioneMatrice.Matrice;
import minermania.giocatore.Giocatore;
import minermania.oggettiPosizionabili.elementi.*;

public class DrawingPanel extends JPanel implements ActionListener {

    public static final int WIDTH = 1056; //x48 1056
    public static final int HEIGHT = 960;

    public static final int TEXTUREHEIGHTWIDHT = 48;//x48
    public static final int ELEMENTSONSCREEN = WIDTH / TEXTUREHEIGHTWIDHT;
    public static final int DEFAULTTEXTURE = 1;
    public static final int UNITDIMENSIONXGAS = 2;
    public static final int UNITDIMENSIONYGAS = 3;
    public static final int UNITDIMENSIONXSHOP = 4;
    public static final int UNITDIMENSIONYSHOP = 3;

    private static final String TEXTUREFOLDERPATH = "./src/minermania/grafica/texture/";
    private static final String SFONDOFOLDERPATH = "sfondo/";
    private static final String ELEMENTIFOLDERPATH = "textureElementi/texturePack";

    private static BufferedImage textureVuoto = new BufferedImage(TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT, BufferedImage.TRANSLUCENT);
    private static BufferedImage textureTerra;
    private static BufferedImage texturePietra;
    private static BufferedImage textureOro;
    private static BufferedImage textureDiamante;
    private static BufferedImage textureBomba;
    private static BufferedImage textureNeve;
    private static BufferedImage textureGiocatore;

    private static BufferedImage textureSfondo;

    private static BufferedImage textureGasStation;
    private static BufferedImage textureShop;
    private static BufferedImage textureUpgradeStation;

    private Matrice matrice;
    private Giocatore giocatore;

    private String giocatore_texturePath = Giocatore.TEXTUREPATH + DEFAULTTEXTURE + Giocatore.STATUSGIOCATORE[0];

    private Color coloreCielo;
    
    private Color cieloGiorno = new Color(1, 170, 255);
    
    private Color cieloNotte = new Color(0, 51, 102);

    private int matriceX;
    private int matriceY;

    private int targetMatriceX;
    private int targetMatriceY;

    private int stepX;
    private int stepY;

    private Timer timerAnimazioni = new Timer(1, this);
    private Timer timerNotteGiorno = new Timer(1000, this);

    private static final int TOTALCICLECOUNT = 48;

    private static final int STEP = TEXTUREHEIGHTWIDHT / TOTALCICLECOUNT;

    private int cicleCount;

    private static boolean rendering = false;
    
    private boolean isGiorno = true;

    public DrawingPanel() {
        setTexturePack(1);
        setSfondo(4);
        setStructure();
        setGiorno(true);
        timerNotteGiorno.start();
    }//end constructor

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == this.timerAnimazioni) {
            
            //Timer animazioni
            if (cicleCount == TOTALCICLECOUNT) {
                //L'animazione della matrice è completa, stoppo il timer
                matrice.setXY(targetMatriceX, targetMatriceY);
                timerAnimazioni.stop();
                rendering = false;
            } else {
                cicleCount++;
                repaint();
            }
        }else if (e.getSource() == this.timerNotteGiorno){
            //Timer gestione Notte e Giorno
            if (isGiorno) {
                isGiorno = false;
                setGiorno(isGiorno);
            }else{
                isGiorno = true;
                setGiorno(isGiorno);
            }
            //Verifico se qualche Thread sta renderizzando
            if (!isRendering()) {
                //Nessuno sta renderizzando
                repaint();
            }
        }

    }//end actionPerformed()
    
    public void setGiorno(boolean isGiorno){
        
            if (isGiorno) {
                coloreCielo = cieloGiorno;
                //Sole
                setSfondo(4);
            }else{
                coloreCielo = cieloNotte;
                //Luna
                setSfondo(5);
            }
    }

    //Metodo per sincronizzare il rendering tra i diversi Thread
    public static boolean isRendering() {
        return rendering;
    }

    public void setMatrice(Matrice matrice) {
        this.matrice = matrice;
        this.targetMatriceX = matrice.getTargetX();
        this.targetMatriceY = matrice.getTargetY();

        this.matriceX = matrice.getX();
        this.matriceY = matrice.getY();

        if (matriceX < targetMatriceX) {
            stepX = STEP;
        } else if (matriceX > targetMatriceX) {
            stepX = -STEP;
        } else {
            stepX = 0;
        }

        if (matriceY < targetMatriceY) {
            stepY = +STEP;
        } else if (matriceY > targetMatriceY) {
            stepY = -STEP;
        } else {
            stepY = 0;
        }

        if (!(stepX == 0) || !(stepY == 0)) {
            cicleCount = 0;
            rendering = true;
            timerAnimazioni.start();
        } else {
            //System.out.println(this.matriceX + ", " + this.matriceY);
            repaint();
        }
    }

    public void setGiocatore(Giocatore giocatore) {
        this.giocatore = giocatore;
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        Graphics2D g2d = (Graphics2D) g;

        renderSfondo(g2d);
        renderStructure(g2d);
        renderMatrice(g2d);
        renderGiocatore(g2d);

    }//end paint()

    //Metodo per renderizzare Matrice, è necessario prima invocare il metodo setMatrice
    private void renderMatrice(Graphics2D g) {

        //Indice i (righe/asseY), scorre solo le righe che entrano nel DrawingPanel
        int iStart = matriceY - 1;
        int iStop = (matriceY + HEIGHT / TEXTUREHEIGHTWIDHT) + 1;
        for (int i = iStart; i < iStop; i++) {

            //Indice j (colonne/asseX), scorre solo le colonne che entrano nel DrawingPanel
            int jStart = matriceX - 1;
            int jStop = (matriceX + WIDTH / TEXTUREHEIGHTWIDHT) + 1;
            for (int j = jStart; j < jStop; j++) {

                int id = matrice.getOggettoPosizionabile(i, j).getID();

                int pixelX = ((j - matriceX) * TEXTUREHEIGHTWIDHT) - (stepX * cicleCount);
                int pixelY = ((i - matriceY) * TEXTUREHEIGHTWIDHT) - (stepY * cicleCount);

                Image texture = textureVuoto;

                switch (id) {
                    case Terra.ID:
                        texture = textureTerra;
                        break;
                    case Pietra.ID:
                        texture = texturePietra;
                        break;
                    case Oro.ID:
                        texture = textureOro;
                        break;
                    case Diamante.ID:
                        texture = textureDiamante;
                        break;
                    case Bomba.ID:
                        texture = textureBomba;
                        break;
                    case Neve.ID:
                        texture = textureNeve;
                        break;
                }
                g.drawImage(texture, pixelX, pixelY, null);

            }
        }

    }//end renderMatrice()

    private void renderGiocatore(Graphics2D g) {
        int pixelX = (giocatore.getX() - targetMatriceX) * TEXTUREHEIGHTWIDHT;
        int pixelY = (giocatore.getY() - targetMatriceY) * TEXTUREHEIGHTWIDHT;
        g.drawImage(updateImage(), pixelX, pixelY, null);
    }//end method renderGiocatore()

    //Metodo per aggiornare l'immagine del giocatore
    private Image updateImage() {
        //Controllo se il giocatore ha cambiato direzione
        if (Giocatore.getOldDirectionGiocatore() != Giocatore.getDirectionGiocatore()) {
            try {
                giocatore.setOldDirectionGiocatore(Giocatore.getDirectionGiocatore());
                giocatore_texturePath = Giocatore.TEXTUREPATH + giocatore.getTextureSelected() + Giocatore.STATUSGIOCATORE[Giocatore.getDirectionGiocatore()];
                textureGiocatore = resizeImage(ImageIO.read(new File(giocatore_texturePath)), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT);
            } catch (IOException ex) {
                Logger.getLogger(DrawingPanel.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return textureGiocatore;
    }//end method updateImage()

    public void setTexturePack(int texturePackID) {

        String bomba_texturePath = TEXTUREFOLDERPATH + ELEMENTIFOLDERPATH + texturePackID + "/bomba.png";
        String diamante_texturePath = TEXTUREFOLDERPATH + ELEMENTIFOLDERPATH + texturePackID + "/diamante.png";
        String neve_texturePath = TEXTUREFOLDERPATH + ELEMENTIFOLDERPATH + texturePackID + "/neve.png";
        String oro_texturePath = TEXTUREFOLDERPATH + ELEMENTIFOLDERPATH + texturePackID + "/oro.png";
        String pietra_texturePath = TEXTUREFOLDERPATH + ELEMENTIFOLDERPATH + texturePackID + "/pietra.png";
        String terra_texturePath = TEXTUREFOLDERPATH + ELEMENTIFOLDERPATH + texturePackID + "/terra.png";
        giocatore_texturePath = Giocatore.TEXTUREPATH + texturePackID + Giocatore.STATUSGIOCATORE[Giocatore.getDirectionGiocatore()];

        try { //Gestione delle texture
            textureTerra = resizeImage(ImageIO.read(new File(terra_texturePath)), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT);
            texturePietra = resizeImage(ImageIO.read(new File(pietra_texturePath)), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT);
            textureOro = resizeImage(ImageIO.read(new File(oro_texturePath)), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT);
            textureDiamante = resizeImage(ImageIO.read(new File(diamante_texturePath)), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT);
            textureBomba = resizeImage(ImageIO.read(new File(bomba_texturePath)), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT);
            textureNeve = resizeImage(ImageIO.read(new File(neve_texturePath)), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT);
            textureGiocatore = resizeImage(ImageIO.read(new File(giocatore_texturePath)), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT);
        } catch (IOException e) {
        }
    }//end method setTexturePack()

    public void setSfondo(int sfondoID) {

        String sfondo_texturePath = TEXTUREFOLDERPATH + SFONDOFOLDERPATH + "/sfondo" + sfondoID + ".png";
        try { //Gestione delle texture
            textureSfondo = resizeImage(ImageIO.read(new File(sfondo_texturePath)), 200, 200);
        } catch (IOException e) {
        }
    }//end method setSfondo()

    public static BufferedImage resizeImage(BufferedImage originalImage, int width, int height) throws IOException {

        BufferedImage resizedImage = new BufferedImage(width, height, BufferedImage.TRANSLUCENT);
        Graphics2D graphics2D = resizedImage.createGraphics();
        graphics2D.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        graphics2D.drawImage(originalImage, 0, 0, width, height, null);
        graphics2D.dispose();
        return resizedImage;
    }//end method resizeImage()

    private void renderSfondo(Graphics2D g2d) {

        //Controllo se la matrice non ricopre tutta la schermata
        if (matrice.getY() < 1) {
            
            int matricePixelX = -matrice.getX() * TEXTUREHEIGHTWIDHT - (stepX * cicleCount); //Calcolo la posizione della matrice in pixel
            int matricePixelY = -matrice.getY() * TEXTUREHEIGHTWIDHT - (stepY * cicleCount); //Calcolo la posizione della matrice in pixel

            g2d.setColor(coloreCielo);

            //Cielo
            int pixelX = 0;
            int pixelY = -((HEIGHT / 2) - matricePixelY);
            g2d.fillRect(0, pixelY, WIDTH, HEIGHT / 2);

            //Sole
            pixelX = (WIDTH / 2 + matricePixelX / 10) - 100;
            pixelY = -(((HEIGHT / 2) - matricePixelY)) / 4;

            g2d.drawImage(textureSfondo, pixelX, pixelY, null);
        }
    }//end method renderBackground()

    private void renderStructure(Graphics2D g2d) {
        //Controllo se la matrice non ricopre tutta la schermata
        if (matrice.getY() < 1) {
            
            int originalXStation = ((Matrice.COLUMNS - ELEMENTSONSCREEN) / 2) + (int) (8 - 0.5); //(8 - 0.5) è il numero del blocco (+1) in cui deve stare
            int originalXShop = ((Matrice.COLUMNS - ELEMENTSONSCREEN) / 2) + (int) (17 - 0.5); //(17 - 0.5) è il numero del blocco (+1) in cui deve stare
            int originalXUpgradeStation = ((Matrice.COLUMNS - ELEMENTSONSCREEN) / 2) + (int) (2 - 0.5); //(2 - 0.5) è il numero del blocco (+1) in cui deve stare

            int pixelY = -matrice.getY() * TEXTUREHEIGHTWIDHT - (stepY * cicleCount);

            int pixelX = (originalXStation - matrice.getX()) * TEXTUREHEIGHTWIDHT - (stepX * cicleCount);
            g2d.drawImage(textureGasStation, pixelX, pixelY - TEXTUREHEIGHTWIDHT * 3, null);

            pixelX = (originalXShop - matrice.getX()) * TEXTUREHEIGHTWIDHT - (stepX * cicleCount);
            g2d.drawImage(textureShop, pixelX, pixelY - TEXTUREHEIGHTWIDHT * 3, null);

            pixelX = (originalXUpgradeStation - matrice.getX()) * TEXTUREHEIGHTWIDHT - (stepX * cicleCount);
            g2d.drawImage(textureUpgradeStation, pixelX, pixelY - TEXTUREHEIGHTWIDHT * 3, null);
        }
    }//end method renderStructure()

    private void setStructure() {
        String shopPath = TEXTUREFOLDERPATH + SFONDOFOLDERPATH + "shop.png";
        String gasStationPath = TEXTUREFOLDERPATH + SFONDOFOLDERPATH + "gasStation.png";
        String upgradeStationPath = TEXTUREFOLDERPATH + SFONDOFOLDERPATH + "upgradeStation.png";
        try { //Gestione delle texture
            textureGasStation = resizeImage(ImageIO.read(new File(gasStationPath)), TEXTUREHEIGHTWIDHT * UNITDIMENSIONXGAS, TEXTUREHEIGHTWIDHT * UNITDIMENSIONYGAS);
            textureShop = resizeImage(ImageIO.read(new File(shopPath)), TEXTUREHEIGHTWIDHT * UNITDIMENSIONXSHOP, TEXTUREHEIGHTWIDHT * UNITDIMENSIONYSHOP);
            textureUpgradeStation = resizeImage(ImageIO.read(new File(upgradeStationPath)), TEXTUREHEIGHTWIDHT * UNITDIMENSIONXSHOP, TEXTUREHEIGHTWIDHT * UNITDIMENSIONYSHOP);
        } catch (IOException e) {

        }
    }//end method setStructure()

}
