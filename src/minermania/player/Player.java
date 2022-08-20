package minermania.player;

public class Player {

    //Attributi:
    private int x;
    private int y;
    private int fuel;
    private int fuelMax;
    private static int playerStatus;
    private int textureSelected = 1;
    private static int oldPlayerStatus = 0;

    //Potenza di scavo dello strumento utilizzato (danno ai blocchi)
    private int power;

    //public static final String TEXTUREPATH = "./src/minermania/grafica/texture/giocatore.gif";
    public static final String TEXTUREPATH = "./src/minermania/graphics/textures/texturePlayer/player";
    public static final String[] PLAYERSTATUSARRAY = {
        "/playerStart.png",
        "/playerRight.png",
        "/playerLeft.png",
        "/playerUp.png",
        "/playerDown.png"};

    private int[] unlockedTexturesArray; //Da aggiungere nel costruttore

    //Metodi:
    public Player(int fuel, int power, int fuelMax, int[] unlockedTexturesArray) {
        this.x = 0;
        this.y = 0;
        this.fuel = fuel;
        this.power = power;
        this.fuelMax = fuelMax;
        this.unlockedTexturesArray = unlockedTexturesArray;
    }

    public void setXY(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setFuel(int fuel) {
        this.fuel = fuel;
    }

    public void setFuelMax(int fuelMax) {
        this.fuelMax = fuelMax;
    }

    public int getFuelMax() {
        return fuelMax;
    }

    public void setPlayerDirection(int status) {
        playerStatus = status;
    }

    public static int getPlayerDirection() {
        return playerStatus;
    }
    
    public void setOldPlayerDirection(int status) {
        oldPlayerStatus = status;
    }

    public static int getOldPlayerDirection() {
        return oldPlayerStatus;
    }

    public void selectTexture(int textureNumber) {
        textureSelected = textureNumber;
    }

    public int getTextureSelected() {
        return textureSelected;
    }

    /*
    Metodo per detrarre carburante. 
    Se il carburante da sottrarre è superiore a quello posseduto il metodo ritorna 0, altrimenti 1.
     */
    public boolean detractFuel(int fuel) {
        if (fuel <= this.fuel) {
            this.fuel = this.fuel - fuel;
            return true;
        } else {
            return false;
        }
    }

    public int getFuel() {
        return fuel;
    }

    //Metodo per settare la potenza con gli upgrade (forse)
    public void setPower(int power) {
        this.power = power;
    }

    public int getPower() {
        return power;
    }

    //Restituisce l'intero array
    public int[] getUnlockedTexturesArray() {
        return unlockedTexturesArray;
    }

    //Restituisce il valore della texture selezionata
    public int isTextureUnlocked(int id) {
        return unlockedTexturesArray[id];
    }

    public void unlockTexture(int id) {
        unlockedTexturesArray[id] = 1;
    }

}//end class
