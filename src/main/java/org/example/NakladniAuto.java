package org.example;

public class NakladniAuto extends Auto{
    private int nosnost;        // kg
    private int aktualniNaklad;
    public NakladniAuto(String znacka, String model, int rokVyroby, int rychlost, int nosnost, int aktualniNaklad) {
        super(znacka, model, rokVyroby, rychlost);
    }
    public void naloz(int kg){
        for(int i = 0; i<aktualniNaklad; i++){
            nosnost++;
        }
    } //– přidá náklad, nesmí překročit nosnost

    public void vyloz(int kg){
        for(int i = 0; i<nosnost; i++){
            if(nosnost != 1){
                nosnost--;
            } else if (nosnost == 0) {
                nosnost++;
            }
        }
    } //– odebere náklad, nesmí klesnout pod 0

    @Override
    public void vypisInfo() {
        NakladniAuto y = new NakladniAuto("bli", "blo", 2005, 40, 90, 50);
    }
    //rozšířená verze vypisInfo()


}

