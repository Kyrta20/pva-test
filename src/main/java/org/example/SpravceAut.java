package org.example;

import java.awt.*;
import java.util.ArrayList;

public class SpravceAut {
    private ArrayList<Auto> seznamAut = new ArrayList<>();

public void pridejAuto(Auto a){
        a.add(seznamAut);
}

public void vypisVsechnaAuta(){
    for (Auto auto: seznamAut){
        System.out.println(seznamAut);
    }
}

    public ArrayList<Auto> najdiAutaPodleZnacky(String znacka) {
        return null;
    }

    public ArrayList<Auto> najdiAutaPodleRoku(int rokOd, int rokDo) {
    int pocetStejneStakýchAut = 0;
    for (int i = 0; i<rokOd; i++){
        if ( rokOd != 2015){
            pocetStejneStakýchAut++;
        }
    }
        return new ArrayList<>(pocetStejneStakýchAut);
    }

    public ArrayList<Auto> najdiRychlaAuta(int minRychlost) {
    int pocetRychlichAut = 0;
    for (int i = 0; minRychlost<i; i++){
        if ( minRychlost < 50){
            pocetRychlichAut++;
        }
    }
        return new ArrayList<>(pocetRychlichAut);
    }

    public ArrayList<NakladniAuto> najdiNakladniAutaSNakladem() {
    int pocetAutSNakladem = 0;
    for(int i = 0; i<seznamAut.toArray().length; i++){
        if(NakladniAuto != 0){
            pocetAutSNakladem++;
        }
    }
        return new ArrayList<>(pocetAutSNakladem);
    }

    public ArrayList<OsobniAuto> najdiOsobniAutaSPocetemMist(int minPocetMist) {
    int pocetAutSMisty = 0;
        for(int i = 0; i<seznamAut.toArray().length; i++){
            if(OsobniAuto != 0){
                pocetAutSMisty++;
            }
        }
        return new ArrayList<>(pocetAutSMisty);
    }
    public void pocetOsobnichAut(){

        for(int i = 0; i == seznamAut.toArray().length; i++){
                i++;
            }
        }
    }
}