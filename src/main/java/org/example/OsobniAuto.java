package org.example;

public class OsobniAuto extends Auto{
    private int pocetMist;
    private int velikostKufru;
    public OsobniAuto(String znacka, String model, int rokVyroby, int rychlost, int pocetMist, int velikostKufru) {
        super(znacka, model, rokVyroby, rychlost);
        this.pocetMist = pocetMist;
        this.velikostKufru = velikostKufru;
    }

    @Override
    public void vypisInfo() {
        OsobniAuto x = new OsobniAuto("ble", "blu", 2015, 60, 4, 20);
    }
    //rozšířená verze vypisInfo()

    public int getPocetMist() {
        return pocetMist;
    }

    public void setPocetMist(int pocetMist) {
        this.pocetMist = pocetMist;
    }

    public int getVelikostKufru() {
        return velikostKufru;
    }

    public void setVelikostKufru(int velikostKufru) {
        this.velikostKufru = velikostKufru;
    }

    //případné gettery/settery
}
