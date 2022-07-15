package minermania.oggettiPosizionabili;

public class OggettoPosizionabile {
    
    //Attributi:
    
    private int row;
    private int column;
    private int durezza;
    
    //Espressa in percentuale
    private int probabilita;
    
    private int id;
    
    //Metodi:
    
    //Costruttore 1
    public OggettoPosizionabile(int row, int column, int durezza, int probabilita, int id){
        this.row = row;
        this.column = column;
        this.durezza = durezza;
        this.probabilita = probabilita;
        this.id = id;
    }
    
    //Costruttore 2
    public OggettoPosizionabile(int durezza, int probabilita, int id){
        this.durezza = durezza;
        this.probabilita = probabilita;
        this.id = id;
    }
    
    //Costruttore 3
    public OggettoPosizionabile(int id){
        this.id = id;
    }
    
    public void setRowColumn(int row, int column){
        this.row = row;
        this.column = column;
    }
    
    public int getRow(){
        return row;
    }
    
    public int getColumn(){
        return column;
    }
    
    public void setDurezza(int durezza){
        this.durezza = durezza;
    }
    
    public int getDurezza(){
        return durezza;
    }
    
    /*
    Metodo per detrarre durezza dai materiali.
    Ritorna la durezza rimanente
    */
    public int detractDurezza(int durezza){
        if (durezza < this.durezza){
            this.durezza = this.durezza - durezza;
            return durezza;
        }else{
            return 0;
        }
    }
    
    public int getID(){
        return id;
    }
    
    public int getProbabilita(){
        return probabilita;
    }

}//end class
