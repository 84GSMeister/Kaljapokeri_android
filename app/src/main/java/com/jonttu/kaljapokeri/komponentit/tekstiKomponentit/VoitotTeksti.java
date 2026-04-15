package com.jonttu.kaljapokeri.komponentit.tekstiKomponentit;

import android.opengl.Matrix;

import com.jonttu.kaljapokeri.assets.Assets;
import com.jonttu.kaljapokeri.grafiikat.Shader;
import com.jonttu.kaljapokeri.grafiikat.Teksti;
import com.jonttu.kaljapokeri.komponentit.Komponentti;
import com.jonttu.kaljapokeri.peli.Peli;

public class VoitotTeksti extends Komponentti {
    private Teksti teksti;
    public VoitotTeksti(String tyyppi) {
        switch (tyyppi) {
            case "pelaaja_voitot" -> {
                super.matrixScaleX = 0.15f;
                super.matrixScaleY = 0.05f;
                super.matrixOffsetX = -0.75f;
                super.matrixOffsetY = 0.1125f;
                this.teksti = new Teksti("P1: " + Peli.pelaajanVoitot, 90, 40);
                super.väri = new float[] {0.5f, 0.5f, 0.5f, 1f};
            }
            case "vihollinen_voitot" -> {
                super.matrixScaleX = 0.15f;
                super.matrixScaleY = 0.05f;
                super.matrixOffsetX = -0.35f;
                super.matrixOffsetY = 0.1125f;
                this.teksti = new Teksti("V1: " + Peli.vihollisenVoitot, 90, 40);
                super.väri = new float[] {0.5f, 0.5f, 0.5f, 1f};
            }
            case "pelaaja_juomat" -> {
                super.matrixScaleX = 0.15f;
                super.matrixScaleY = 0.05f;
                super.matrixOffsetX = 0.35f;
                super.matrixOffsetY = 0.1125f;
                this.teksti = new Teksti("P2: " + Peli.pelaajanJuomat, 90, 40);
                super.väri = new float[] {0.5f, 0.5f, 0.5f, 1f};
            }
            case "vihollinen_juomat" -> {
                super.matrixScaleX = 0.15f;
                super.matrixScaleY = 0.05f;
                super.matrixOffsetX = 0.75f;
                super.matrixOffsetY = 0.1125f;
                this.teksti = new Teksti("V2: " + Peli.vihollisenJuomat, 90, 40);
                super.väri = new float[] {0.5f, 0.5f, 0.5f, 1f};
            }
        }
    }

    public void piirrä(Shader shader) {
        float[] sijaintiMatriisi = new float[16];
        Matrix.setIdentityM(sijaintiMatriisi, 0);
        Matrix.translateM(sijaintiMatriisi, 0, matrixOffsetX, matrixOffsetY, 0);
        Matrix.scaleM(sijaintiMatriisi, 0, matrixScaleX, matrixScaleY, 1);
        shader.setLocation(sijaintiMatriisi);
        shader.setColor(väri);
        shader.setSampler(0);
        teksti.bind(0);
        Assets.annaNeliöModel().draw();
    }

    public void piirrä(String uusiTeksti, Shader shader) {
        float[] sijaintiMatriisi = new float[16];
        Matrix.setIdentityM(sijaintiMatriisi, 0);
        Matrix.translateM(sijaintiMatriisi, 0, matrixOffsetX, matrixOffsetY, 0);
        Matrix.scaleM(sijaintiMatriisi, 0, matrixScaleX, matrixScaleY, 1);
        shader.setLocation(sijaintiMatriisi);
        shader.setColor(väri);
        shader.setSampler(0);
        teksti.päivitäTeksti(uusiTeksti);
        teksti.bind(0);
        Assets.annaNeliöModel().draw();
    }
}
