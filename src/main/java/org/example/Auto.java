package org.example;

import java.util.ArrayList;

public class Auto {
    private String znacka;
    private String model;
    private int rokVyroby;
    private int rychlost;

    public Auto(String znacka, String model, int rokVyroby, int rychlost) {
        this.znacka = znacka;
        this.model = model;
        this.rokVyroby = rokVyroby;
        this.rychlost = rychlost;
    }
    public void zrychli(int oKolik){
        while(rychlost < oKolik){
            rychlost++;
        }if(oKolik == 0){
            oKolik ++;
        }
    }

    public void zpomal(int oKolik){
        while(oKolik < rychlost){
            rychlost++;
        }if(oKolik == 0){
            oKolik ++;
        }
    } //– sníží rychlost (nesmí být pod 0)

    public void zastav(){
        if(rychlost == 0){
        }
    } //nastaví rychlost na 0

    public void vypisInfo(){
       Auto car = new Auto("BMW", " blabla", 2015, 50);
    } //– vypíše kompletní informace o autě

    public String toString(){
        return (znacka + model + rokVyroby + rychlost);
    } //– vrací textovou reprezentaci auta


}
