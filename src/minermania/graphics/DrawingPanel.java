package minermania.graphics;

import minermania.placeables.elements.*;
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
import javax.imageio.ImageIO;
import javax.swing.Timer;
import minermania.Gameplay;
import static minermania.Gameplay.inOptions;
import minermania.Matrix;
import minermania.player.Player;

public class DrawingPanel extends JPanel implements ActionListener {

    //Attributi;
    //Dimensioni interfaccia
    public static final int WIDTH = 1056; //x48 1056
    public static final int HEIGHT = 960;

    //Dimensioni texture blocchi e sole
    public static final int TEXTUREHEIGHTWIDHT = 48;//x48
    public static final int SUNMOONHEIGHTWIDHT = 100;

    //Costanti
    public static final int ELEMENTSONSCREEN = WIDTH / TEXTUREHEIGHTWIDHT;
    public static final int DEFAULTTEXTURE = 1;

    //Dimensioni strutture
    public static final int UNITDIMENSIONXGAS = 2;
    public static final int UNITDIMENSIONYGAS = 3;
    public static final int UNITDIMENSIONXSHOP = 4;
    public static final int UNITDIMENSIONYSHOP = 3;

    //Percorsi relativi noti ricorrenti
    private static final String TEXTURESFOLDERPATH = "./src/minermania/graphics/textures/";
    private static final String BACKGROUNDFOLDERPATH = "background/";
    private static final String ELEMENTSFOLDERPATH = "textureElements/texturePack";

    //Oggetti adibiti all'immagine dei blocchi/sfondo/strutture
    private static BufferedImage emptyTexture = new BufferedImage(TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT, BufferedImage.TRANSLUCENT);
    private static BufferedImage dirtTexture;
    private static BufferedImage stoneTexture;
    private static BufferedImage goldTexture;
    private static BufferedImage diamondTexture;
    private static BufferedImage bombTexture;
    private static BufferedImage snowTexture;
    private static BufferedImage playerTexture;
    private static BufferedImage backgroundTexture;
    private static BufferedImage asStationTexture;
    private static BufferedImage shopTexture;
    private static BufferedImage ugradeStationTexture;
    private static BufferedImage sunTexture;
    private static BufferedImage moonTexture;

    private Matrix matrix;
    private Player player;

    private String playerTexturePath = Player.TEXTUREPATH + DEFAULTTEXTURE + Player.FILE_PLAYERSTATUSARRAY[0];

    //Colori per lo sfondo e atributi per gestire il colore dello sfondo
    private Color skyColor;
    private static final Color DAY_COLOR = new Color(1, 170, 255);
    private static final Color NIGHT_COLOR = new Color(0, 51, 102);

    //1 minuto
    private Timer nightDayTimer = new Timer(1 * 60000, this);
    private boolean isDay = true;

    //Attributi per gestire le animazioni
    private Timer animationTimer = new Timer(3, this);
    private static final int TOTALCICLECOUNT = 16;
    private static final int STEP = TEXTUREHEIGHTWIDHT / TOTALCICLECOUNT;
    private int cicleCount;
    private static boolean rendering = false;
    private int XMatrix;
    private int YMatrix;
    private int targetXMatrice;
    private int targetYMatrice;
    private int stepX;
    private int stepY;

    //Metodi:
    public DrawingPanel() {
        setTexturesPack(1);
        setStructure();
        setDayNight();
        nightDayTimer.start();
    }//end constructor

    //Metodo richiamato dai timer attivi nella classe
    @Override
    public void actionPerformed(ActionEvent e) {

        //Controllo se sono nelle impostazioni
        if (inOptions) {
            //Se sono nella schermata delle impostazioni non faccio nulla
            return;
        }

        //Controllo da chi è stato richiamato il metodo
        if (e.getSource() == this.animationTimer) {
            //Timer animazioni
            if (cicleCount == TOTALCICLECOUNT) {
                //L'animazione della matrice è completa, stoppo il timer
                matrix.setXY(targetXMatrice, targetYMatrice);
                animationTimer.stop();
                rendering = false;
            } else {
                cicleCount++;
                repaint();
            }
        } else if (e.getSource() == this.nightDayTimer) {
            //Timer gestione Notte e Giorno
            if (isDay) {
                isDay = false;
            } else {
                isDay = true;
            }
            setDayNight();//Imposto il giorno/notte
            matrix.setSnow(isDay);
        }
    }//end method actionPerformed()

    //Funzione per impostare il giorno o la notte
    private void setDayNight() {
        if (isDay) {
            skyColor = DAY_COLOR;
            //Sole
            setTextureDayNight();
        } else {
            skyColor = NIGHT_COLOR;
            //Luna
            setTextureDayNight();
        }
    }//end method setDayNight()

    //Metodo per impostare la texture del sole/luna
    private void setTextureDayNight() {
        String backgroundTexturePath;
        if (isDay) {
            backgroundTexturePath = TEXTURESFOLDERPATH + BACKGROUNDFOLDERPATH + "/sun.png";
        } else {
            backgroundTexturePath = TEXTURESFOLDERPATH + BACKGROUNDFOLDERPATH + "/moon.png";
        }
        try { //Gestione della texture
            backgroundTexture = resizeImage(ImageIO.read(new File(backgroundTexturePath)), SUNMOONHEIGHTWIDHT, SUNMOONHEIGHTWIDHT);
        } catch (IOException e) {
            new Gameplay().error("<html>Si è verificato un errore nella lettura delle texture.<br>Si prega di contattare gli sviluppatori.</html>");
        }
    }//end method setTextureDayNight()

    //Metodo per impostare la texturePack dei blocchi e giocatore
    public void setTexturesPack(int texturePackID) {

        String bombTexturePath = TEXTURESFOLDERPATH + ELEMENTSFOLDERPATH + texturePackID + "/" + Bomb.TEXTURENAME;
        String diamondTexturePath = TEXTURESFOLDERPATH + ELEMENTSFOLDERPATH + texturePackID + "/" + Diamond.TEXTURENAME;
        String snowTexturePath = TEXTURESFOLDERPATH + ELEMENTSFOLDERPATH + texturePackID + "/" + Snow.TEXTURENAME;
        String goldTexturePath = TEXTURESFOLDERPATH + ELEMENTSFOLDERPATH + texturePackID + "/" + Gold.TEXTURENAME;
        String stoneTexturePath = TEXTURESFOLDERPATH + ELEMENTSFOLDERPATH + texturePackID + "/" + Stone.TEXTURENAME;
        String dirtTexturePath = TEXTURESFOLDERPATH + ELEMENTSFOLDERPATH + texturePackID + "/" + Dirt.TEXTURENAME;
        playerTexturePath = Player.TEXTUREPATH + texturePackID + Player.FILE_PLAYERSTATUSARRAY[Player.getPlayerDirection()];

        try { //Gestione delle texture
            dirtTexture = resizeImage(ImageIO.read(new File(dirtTexturePath)), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT);
            stoneTexture = resizeImage(ImageIO.read(new File(stoneTexturePath)), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT);
            goldTexture = resizeImage(ImageIO.read(new File(goldTexturePath)), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT);
            diamondTexture = resizeImage(ImageIO.read(new File(diamondTexturePath)), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT);
            bombTexture = resizeImage(ImageIO.read(new File(bombTexturePath)), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT);
            snowTexture = resizeImage(ImageIO.read(new File(snowTexturePath)), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT);
            playerTexture = resizeImage(ImageIO.read(new File(playerTexturePath)), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT);
        } catch (IOException e) {
            new Gameplay().error("<html>Si è verificato un errore nella lettura delle texture.<br>Si prega di contattare gli sviluppatori.</html>");
        }
    }//end method setTexturePack()

    //Metodo per impostare le texture delle strutture
    private void setStructure() {
        String shopPath = TEXTURESFOLDERPATH + BACKGROUNDFOLDERPATH + "shop.png";
        String gasStationPath = TEXTURESFOLDERPATH + BACKGROUNDFOLDERPATH + "gasStation.png";
        String upgradeStationPath = TEXTURESFOLDERPATH + BACKGROUNDFOLDERPATH + "upgradeStation.png";
        try { //Gestione delle texture
            asStationTexture = resizeImage(ImageIO.read(new File(gasStationPath)), TEXTUREHEIGHTWIDHT * UNITDIMENSIONXGAS, TEXTUREHEIGHTWIDHT * UNITDIMENSIONYGAS);
            shopTexture = resizeImage(ImageIO.read(new File(shopPath)), TEXTUREHEIGHTWIDHT * UNITDIMENSIONXSHOP, TEXTUREHEIGHTWIDHT * UNITDIMENSIONYSHOP);
            ugradeStationTexture = resizeImage(ImageIO.read(new File(upgradeStationPath)), TEXTUREHEIGHTWIDHT * UNITDIMENSIONXSHOP, TEXTUREHEIGHTWIDHT * UNITDIMENSIONYSHOP);
        } catch (IOException e) {
            new Gameplay().error("<html>Si è verificato un errore nella lettura delle texture.<br>Si prega di contattare gli sviluppatori.</html>");
        }
    }//end method setStructure()

    //Metodo per sincronizzare il rendering tra i diversi Thread
    public static boolean isRendering() {
        return rendering;
    }

    //Si occupa di salvare e spostare la matrice, dal suo stato attuale al target (XMatrice -> targetXMatrice)
    public void setMatrix(Matrix matrix) {
        this.matrix = matrix;
        this.targetXMatrice = matrix.getTargetX();
        this.targetYMatrice = matrix.getTargetY();

        this.XMatrix = matrix.getX();
        this.YMatrix = matrix.getY();

        if (XMatrix < targetXMatrice) {
            stepX = STEP;
        } else if (XMatrix > targetXMatrice) {
            stepX = -STEP;
        } else {
            stepX = 0;
        }

        if (YMatrix < targetYMatrice) {
            stepY = +STEP;
        } else if (YMatrix > targetYMatrice) {
            stepY = -STEP;
        } else {
            stepY = 0;
        }

        if (!(stepX == 0) || !(stepY == 0)) {
            cicleCount = 0;
            rendering = true;
            animationTimer.start();
        } else {
            repaint();
        }
    }//end method setMatrix()

    //Salvo il Player
    public void setPlayer(Player player) {
        this.player = player;
    }

    //Metodo richiamato dai repaint(), si occupa di renderizzare l'interfaccia
    @Override
    public void paint(Graphics g) {
        super.paint(g);

        Graphics2D g2d = (Graphics2D) g;

        backgroundRendering(g2d);
        structureRendering(g2d);
        matrixRendering(g2d);
        playerRendering(g2d);
    }//end paint()

    //Metodo per renderizzare Matrix, è NECESSARIO prima invocare il metodo setMatrix
    private void matrixRendering(Graphics2D g) {
        //Indice i (righe/asseY), scorre solo le righe che entrano nel DrawingPanel
        int iStart = YMatrix - 1;
        int iStop = (YMatrix + HEIGHT / TEXTUREHEIGHTWIDHT) + 1;
        for (int i = iStart; i < iStop; i++) {

            //Indice j (colonne/asseX), scorre solo le colonne che entrano nel DrawingPanel
            int jStart = XMatrix - 1;
            int jStop = (XMatrix + WIDTH / TEXTUREHEIGHTWIDHT) + 1;
            for (int j = jStart; j < jStop; j++) {

                int id = matrix.getPlaceable(i, j).getID();

                int pixelX = ((j - XMatrix) * TEXTUREHEIGHTWIDHT) - (stepX * cicleCount);
                int pixelY = ((i - YMatrix) * TEXTUREHEIGHTWIDHT) - (stepY * cicleCount);

                Image texture = emptyTexture;

                switch (id) {
                    case Dirt.ID:
                        texture = dirtTexture;
                        break;
                    case Stone.ID:
                        texture = stoneTexture;
                        break;
                    case Gold.ID:
                        texture = goldTexture;
                        break;
                    case Diamond.ID:
                        texture = diamondTexture;
                        break;
                    case Bomb.ID:
                        texture = bombTexture;
                        break;
                    case Snow.ID:
                        texture = snowTexture;
                        break;
                }
                g.drawImage(texture, pixelX, pixelY, null);
            }
        }
    }//end method matrixRendering()

    //Metodo per renderizzare Player, è NECESSARIO prima invocare il metodo setMatrix e setPlayer
    private void playerRendering(Graphics2D g) {
        int pixelX = (player.getX() - targetXMatrice) * TEXTUREHEIGHTWIDHT;
        int pixelY = (player.getY() - targetYMatrice) * TEXTUREHEIGHTWIDHT;
        g.drawImage(updateImage(), pixelX, pixelY, null);
    }//end method playerRendering()

    //Metodo per aggiornare l'immagine del giocatore
    private Image updateImage() {
        //Controllo se il giocatore ha cambiato direzione
        if (Player.getOldPlayerDirection() != Player.getPlayerDirection()) {
            //Solo se cambia posizione aggiorno l'immagine del giocatore
            try {
                player.setOldPlayerDirection(Player.getPlayerDirection());
                playerTexturePath = Player.TEXTUREPATH + player.getTextureSelected() + Player.FILE_PLAYERSTATUSARRAY[Player.getPlayerDirection()];
                playerTexture = resizeImage(ImageIO.read(new File(playerTexturePath)), TEXTUREHEIGHTWIDHT, TEXTUREHEIGHTWIDHT);
            } catch (IOException ex) {
                new Gameplay().error("<html>Si è verificato un errore nella lettura delle texture.<br>Si prega di contattare gli sviluppatori.</html>");
            }
        }
        return playerTexture;
    }//end method updateImage()

    //Metodo che restituisce l'immagine scalata passato per oggetto
    public static BufferedImage resizeImage(BufferedImage originalImage, int width, int height) throws IOException {
        BufferedImage resizedImage = new BufferedImage(width, height, BufferedImage.TRANSLUCENT);
        Graphics2D graphics2D = resizedImage.createGraphics();
        graphics2D.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        graphics2D.drawImage(originalImage, 0, 0, width, height, null);
        graphics2D.dispose();
        return resizedImage;
    }//end method resizeImage()

    //Metodo per renderizzare lo sfondo e il sole/luna
    private void backgroundRendering(Graphics2D g2d) {
        //Controllo se la matrice non ricopre tutta la schermata
        if (matrix.getY() < 1) {

            int matricePixelX = -matrix.getX() * TEXTUREHEIGHTWIDHT - (stepX * cicleCount); //Calcolo la posizione della matrice in pixel
            int matricePixelY = -matrix.getY() * TEXTUREHEIGHTWIDHT - (stepY * cicleCount); //Calcolo la posizione della matrice in pixel

            g2d.setColor(skyColor);

            //Cielo
            int pixelX = 0;
            int pixelY = -((HEIGHT / 2) - matricePixelY);
            g2d.fillRect(0, pixelY, WIDTH, HEIGHT / 2);

            //Sole
            pixelX = (WIDTH / 2 + matricePixelX / 10) - 100;
            pixelY = -(((HEIGHT / 2) - matricePixelY)) / 4;

            g2d.drawImage(backgroundTexture, pixelX, pixelY, null);
        }
    }//end method backgroundRendering()

    //Metodo per renderizzare le strutture
    private void structureRendering(Graphics2D g2d) {
        //Controllo se la matrice non ricopre tutta la schermata
        if (matrix.getY() < 1) {
            int originalXStation = ((matrix.getColumns() - ELEMENTSONSCREEN) / 2) + (int) (8 - 0.5); //(8 - 0.5) è il numero del blocco (+1) in cui deve stare
            int originalXShop = ((matrix.getColumns() - ELEMENTSONSCREEN) / 2) + (int) (17 - 0.5); //(17 - 0.5) è il numero del blocco (+1) in cui deve stare
            int originalXUpgradeStation = ((matrix.getColumns() - ELEMENTSONSCREEN) / 2) + (int) (2 - 0.5); //(2 - 0.5) è il numero del blocco (+1) in cui deve stare

            int pixelY = -matrix.getY() * TEXTUREHEIGHTWIDHT - (stepY * cicleCount);

            int pixelX = (originalXStation - matrix.getX()) * TEXTUREHEIGHTWIDHT - (stepX * cicleCount);
            g2d.drawImage(asStationTexture, pixelX, pixelY - TEXTUREHEIGHTWIDHT * 3, null);

            pixelX = (originalXShop - matrix.getX()) * TEXTUREHEIGHTWIDHT - (stepX * cicleCount);
            g2d.drawImage(shopTexture, pixelX, pixelY - TEXTUREHEIGHTWIDHT * 3, null);

            pixelX = (originalXUpgradeStation - matrix.getX()) * TEXTUREHEIGHTWIDHT - (stepX * cicleCount);
            g2d.drawImage(ugradeStationTexture, pixelX, pixelY - TEXTUREHEIGHTWIDHT * 3, null);
        }
    }//end method structureRendering()
}//end class
