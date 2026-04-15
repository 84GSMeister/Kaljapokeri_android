package com.jonttu.kaljapokeri.komponentit;

import com.jonttu.kaljapokeri.assets.Assets;
import com.jonttu.kaljapokeri.grafiikat.Shader;
import com.jonttu.kaljapokeri.grafiikat.Tekstuuri;
import com.jonttu.kaljapokeri.peli.Peli;

public class VoittajaSplash extends Komponentti {
    private Tekstuuri voititTekstuuri;
    private Tekstuuri hävisitTekstuuri;
    private Tekstuuri tasapeliTekstuuri;
    public VoittajaSplash() {
        super.matrixScaleX = 0.8f;
        super.matrixScaleY = 0.20f;
        super.matrixOffsetX = 0;
        super.matrixOffsetY = 0.575f;
        this.voititTekstuuri = Assets.voititTekstuuri;
        this.hävisitTekstuuri = Assets.hävisitTekstuuri;
        this.tasapeliTekstuuri = Assets.tasapeliTekstuuri;
        super.väri = new float[] {0.5f, 0.5f, 0.5f, 1f};
    }

    @Override
    public void piirrä(Shader shader) {
        if (Peli.pelinTila == Peli.PelinTila.VALMIS) {
            if (Peli.annaVoittajaTeksti() == "pelaaja") super.tekstuuri = voititTekstuuri;
            else if (Peli.annaVoittajaTeksti() == "vihollinen") super.tekstuuri = hävisitTekstuuri;
            else super.tekstuuri = tasapeliTekstuuri;
            super.piirrä(shader);
        }
    }
}
