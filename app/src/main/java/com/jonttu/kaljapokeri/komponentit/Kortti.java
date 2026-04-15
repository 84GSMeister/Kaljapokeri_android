package com.jonttu.kaljapokeri.komponentit;

import android.opengl.Matrix;

import com.jonttu.kaljapokeri.assets.Assets;
import com.jonttu.kaljapokeri.grafiikat.Shader;
import com.jonttu.kaljapokeri.grafiikat.Tekstuuri;

import java.util.Random;

public class Kortti extends Komponentti {
    public static int arvot = 8;
    public static float kortinLeveys = 0.4f;
    private int arvo = 0;
    private boolean valittu = false;
    private boolean vihollisenKortti = false;
    private boolean piilotettu = false;
    public float sijX = 0, sijY = 0; // Kortin liikettä voisi mallintaa myös matrixOffsetin kautta,
    public float kohdeX = 0, kohdeY = 0; // mutta ajattelin sijainti- ja kohdemuuttujien olevan selkeämpi ratkaisu.
    public float rotY = 0, kohdeRotY = 0; // myös rotaatiota voidaan mallintaa tällä tavalla
    private final Random random = new Random();

    public Kortti(String kortinSijainti) {
        super.matrixOffsetX = 0;
        super.matrixOffsetY = 0;
        super.matrixScaleX = 0.1f; // Kortin leveys on 1/10 näytön leveydestä
        super.matrixScaleY = 0.08f; // Kortin korkeus on 8% näytön korkeudesta
        super.matrixRotY = 45;

        this.arvo = random.nextInt(arvot);
        this.valittu = false;

        // Matriisimuunnosten arvot on laskettu osuutena näytön koosta
        switch (kortinSijainti) {
            case "pelaaja1" -> {
                matrixOffsetX = -kortinLeveys * 2;
                matrixOffsetY = -0.8f;
            }
            case "pelaaja2" -> {
                matrixOffsetX = -kortinLeveys;
                matrixOffsetY = -0.8f;
            }
            case "pelaaja3" -> {
                matrixOffsetX = 0;
                matrixOffsetY = -0.8f;
            }
            case "pelaaja4" -> {
                matrixOffsetX = kortinLeveys;
                matrixOffsetY = -0.8f;
            }
            case "pelaaja5" -> {
                matrixOffsetX = kortinLeveys * 2;
                matrixOffsetY = -0.8f;
            }
            case "vihollinen1" -> {
                matrixOffsetX = -kortinLeveys * 2;
                matrixOffsetY = -0.2f;
                piilotettu = true;
                vihollisenKortti = true;
            }
            case "vihollinen2" -> {
                matrixOffsetX = -kortinLeveys;
                matrixOffsetY = -0.2f;
                piilotettu = true;
                vihollisenKortti = true;
            }
            case "vihollinen3" -> {
                matrixOffsetX = 0;
                matrixOffsetY = -0.2f;
                piilotettu = true;
                vihollisenKortti = true;
            }
            case "vihollinen4" -> {
                matrixOffsetX = kortinLeveys;
                matrixOffsetY = -0.2f;
                piilotettu = true;
                vihollisenKortti = true;
            }
            case "vihollinen5" -> {
                matrixOffsetX = kortinLeveys * 2;
                matrixOffsetY = -0.2f;
                piilotettu = true;
                vihollisenKortti = true;
            }
        }
    }
    public void nollaa() {
        this.valittu = false;
        if (vihollisenKortti) piilotettu = true;
        this.vaihdaRandom();
        this.sijX = 0;
        this.sijY = 0;
        this.kohdeX = 0;
        this.kohdeY = 0;
    }
    public void vaihdaRandom() {
        this.arvo = random.nextInt(arvot);
    }
    public int annaArvo() {
        return arvo;
    }
    public boolean valittu() {
        return valittu;
    }
    public void valitse() {
        valittu = !valittu;
        if (valittu) kohdeY = 0.1f;
        else kohdeY = 0;
    }
    public void paljasta() {
        if (piilotettu) piilotettu = false;
    }

    private float[] annaArvonMukainenVäri(int arvo) {
        switch (arvo) {
            case 1: return new float[] {0, 1, 0, 1f}; //Vihreä
            case 2: return new float[] {0, 0, 1, 1f}; //Sininen
            case 3: return new float[] {0.5f, 0, 1, 1f}; //Violetti
            case 4: return new float[] {1, 0.5f, 0, 1f}; //Oranssi
            case 5: return new float[] {1, 0, 0, 1f}; //Punainen
            case 6: return new float[] {0, 1, 1, 1f}; //Turkoosi
            case 7: return new float[] {0, 0, 0.5f, 1f}; //Tummansininen
            default: return new float[] {1, 1, 1, 1f}; //Valkoinen
        }
    }

    public static Tekstuuri annaArvonmukainenTekstuuri(int arvo) {
        switch (arvo) {
            case 7: return Assets.kaljaSandelsTekstuuri;
            case 6: return Assets.kaljaOlviTekstuuri;
            case 5: return Assets.kaljaKarhuTekstuuri;
            case 4: return Assets.kaljaAlecoqTekstuuri;
            case 3: return Assets.kaljaLapinkultaTekstuuri;
            case 2: return Assets.kaljaKarjalaTekstuuri;
            case 1: return Assets.kaljaOlutTekstuuri;
            default: return Assets.kaljaKupariTekstuuri;
        }
    }
    @Override
    public void piirrä(Shader shader) {
        float[] mat1 = new float[16];
        Matrix.setIdentityM(mat1, 0);
        Matrix.translateM(mat1, 0, matrixOffsetX + sijX, matrixOffsetY + sijY, 0);
        Matrix.scaleM(mat1, 0, matrixScaleX, matrixScaleY, 1);
        float[] rotMatrix = new float[16];
        Matrix.setIdentityM(rotMatrix, 0);
        Matrix.setRotateM(rotMatrix, 0, rotY, 0, 1, 0);
        Matrix.multiplyMM(mat1, 0, mat1, 0, rotMatrix, 0);
        shader.bind();
        shader.setLocation(mat1);
        shader.setColor(annaArvonMukainenVäri(this.arvo));
        shader.setSampler(0);
        if (piilotettu) Assets.korttiSelkäTekstuuri.bind(0);
        else annaArvonmukainenTekstuuri(this.arvo).bind(0);
        Assets.annaNeliöModel().draw();
    }
}
