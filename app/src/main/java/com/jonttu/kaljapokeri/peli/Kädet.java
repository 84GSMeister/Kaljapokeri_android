package com.jonttu.kaljapokeri.peli;

import com.jonttu.kaljapokeri.komponentit.Kortti;

import java.util.ArrayList;

public class Kädet {

    /**
     * En tiiä oisko tän saanu siistimmäksi mutta hoitaa asian.
     * Jokaisella eri kädellä on oma pistemäärä, jonka perusteella
     * voidaan verrata käsiä ja määrittää voittaja.
     * @param kortit käsi
     * @return käden mukaisen pisteet
     */
    public static int laskePisteet(ArrayList<Kortti> kortit) {
        int santut = 0;
        int olvit = 0;
        int karhut = 0;
        int alecoqit = 0;
        int lapparit = 0;
        int karjalat = 0;
        int olutoluet = 0;
        int kuparit = 0;
        for (Kortti kortti : kortit) {
            if (kortti.annaArvo() == 7) santut++;
            else if (kortti.annaArvo() == 6) olvit++;
            else if (kortti.annaArvo() == 5) karhut++;
            else if (kortti.annaArvo() == 4) alecoqit++;
            else if (kortti.annaArvo() == 3) lapparit++;
            else if (kortti.annaArvo() == 2) karjalat++;
            else if (kortti.annaArvo() == 1) olutoluet++;
            else if (kortti.annaArvo() == 0) kuparit++;
        }

        int pisteet = 0;
        // Vitoset
        if (santut == 5) pisteet = 116;
        else if (olvit == 5) pisteet = 115;
        else if (karhut == 5) pisteet = 114;
        else if (alecoqit == 5) pisteet = 113;
        else if (lapparit == 5) pisteet = 112;
        else if (karjalat == 5) pisteet = 111;
        else if (olutoluet == 5) pisteet = 110;
        else if (kuparit == 5) pisteet = 109;

            // Neloset
        else if (santut == 4) pisteet = 108;
        else if (olvit == 4) pisteet = 107;
        else if (karhut == 4) pisteet = 106;
        else if (alecoqit == 4) pisteet = 105;
        else if (lapparit == 4) pisteet = 104;
        else if (karjalat == 4) pisteet = 103;
        else if (olutoluet == 4) pisteet = 102;
        else if (kuparit == 4) pisteet = 101;

            // Täyskäsi - Kolmoset
        else if (santut == 3) {
            if (olvit == 2) pisteet = 100;
            else if (karhut == 2) pisteet = 99;
            else if (alecoqit == 2) pisteet = 98;
            else if (lapparit == 2) pisteet = 97;
            else if (karjalat == 2) pisteet = 96;
            else if (olutoluet == 2) pisteet = 95;
            else if (kuparit == 2) pisteet = 94;
            else pisteet = 44;
        }
        else if (olvit == 3) {
            if (santut == 2) pisteet = 93;
            else if (karhut == 2) pisteet = 92;
            else if (alecoqit == 2) pisteet = 91;
            else if (lapparit == 2) pisteet = 90;
            else if (karjalat == 2) pisteet = 89;
            else if (olutoluet == 2) pisteet = 88;
            else if (kuparit == 2) pisteet = 87;
            else pisteet = 43;
        }
        else if (karhut == 3) {
            if (santut == 2) pisteet = 86;
            else if (olvit == 2) pisteet = 85;
            else if (alecoqit == 2) pisteet = 84;
            else if (lapparit == 2) pisteet = 83;
            else if (karjalat == 2) pisteet = 82;
            else if (olutoluet == 2) pisteet = 81;
            else if (kuparit == 2) pisteet = 80;
            else pisteet = 42;
        }
        else if (alecoqit == 3) {
            if (santut == 2) pisteet = 79;
            else if (olvit == 2) pisteet = 78;
            else if (karhut == 2) pisteet = 77;
            else if (lapparit == 2) pisteet = 76;
            else if (karjalat == 2) pisteet = 75;
            else if (olutoluet == 2) pisteet = 74;
            else if (kuparit == 2) pisteet = 73;
            else pisteet = 41;
        }
        else if (lapparit == 3) {
            if (santut == 2) pisteet = 72;
            else if (olvit == 2) pisteet = 71;
            else if (karhut == 2) pisteet = 70;
            else if (alecoqit == 2) pisteet = 69;
            else if (karjalat == 2) pisteet = 68;
            else if (olutoluet == 2) pisteet = 67;
            else if (kuparit == 2) pisteet = 66;
            else pisteet = 40;
        }
        else if (karjalat == 3) {
            if (santut == 2) pisteet = 65;
            else if (olvit == 2) pisteet = 64;
            else if (karhut == 2) pisteet = 63;
            else if (alecoqit == 2) pisteet = 62;
            else if (lapparit == 2) pisteet = 61;
            else if (olutoluet == 2) pisteet = 60;
            else if (kuparit == 2) pisteet = 59;
            else pisteet = 39;
        }
        else if (olutoluet == 3) {
            if (santut == 2) pisteet = 58;
            else if (olvit == 2) pisteet = 57;
            else if (karhut == 2) pisteet = 56;
            else if (alecoqit == 2) pisteet = 55;
            else if (lapparit == 2) pisteet = 54;
            else if (karjalat == 2) pisteet = 53;
            else if (kuparit == 2) pisteet = 52;
            else pisteet = 38;
        }
        else if (kuparit == 3) {
            if (santut == 2) pisteet = 51;
            else if (olvit == 2) pisteet = 50;
            else if (karhut == 2) pisteet = 49;
            else if (alecoqit == 2) pisteet = 48;
            else if (lapparit == 2) pisteet = 47;
            else if (karjalat == 2) pisteet = 46;
            else if (olutoluet == 2) pisteet = 45;
            else pisteet = 37;
        }

        // 2 Paria - 1 Pari
        else if (santut == 2) {
            if (olvit == 2) pisteet = 36;
            else if (karhut == 2) pisteet = 35;
            else if (alecoqit == 2) pisteet = 34;
            else if (lapparit == 2) pisteet = 33;
            else if (karjalat == 2) pisteet = 32;
            else if (olutoluet == 2) pisteet = 31;
            else if (kuparit == 2) pisteet = 30;
            else pisteet = 8;
        }
        else if (olvit == 2) {
            if (karhut == 2) pisteet = 29;
            else if (alecoqit == 2) pisteet = 28;
            else if (lapparit == 2) pisteet = 27;
            else if (karjalat == 2) pisteet = 26;
            else if (olutoluet == 2) pisteet = 25;
            else if (kuparit == 2) pisteet = 24;
            else pisteet = 7;
        }
        else if (karhut == 2) {
            if (alecoqit == 2) pisteet = 23;
            else if (lapparit == 2) pisteet = 22;
            else if (karjalat == 2) pisteet = 21;
            else if (olutoluet == 2) pisteet = 20;
            else if (kuparit == 2) pisteet = 19;
            else pisteet = 6;
        }
        else if (alecoqit == 2) {
            if (lapparit == 2) pisteet = 18;
            else if (karjalat == 2) pisteet = 17;
            else if (olutoluet == 2) pisteet = 16;
            else if (kuparit == 2) pisteet = 15;
            else pisteet = 5;
        }
        else if (lapparit == 2) {
            if (karjalat == 2) pisteet = 14;
            else if (olutoluet == 2) pisteet = 13;
            else if (kuparit == 2) pisteet = 12;
            else pisteet = 4;
        }
        else if (karjalat == 2) {
            if (olutoluet == 2) pisteet = 11;
            else if (kuparit == 2) pisteet = 10;
            else pisteet = 3;
        }
        else if (olutoluet == 2) {
            if (kuparit == 2) pisteet = 9;
            else pisteet = 2;
        }
        else if (kuparit == 2) pisteet = 1;

        return pisteet;
    }

    public enum KäsiTyypit {
        VITOSET,
        NELOSET,
        TÄYSKÄSI,
        KOLMOSET,
        PARI2,
        PARI,
        PASKAA;

        @Override
        public String toString() {
            String uusiNimi;
            if (this.name().equals("PARI2")) {
                uusiNimi = "2 Paria";
            }
            else {
                char x = this.name().charAt(0);
                uusiNimi = x + this.name().substring(1).toLowerCase();
            }
            return uusiNimi;
        }
    }

    /**
     * Sama kuin edellisessä, mutta määritellään kädelle nimi tulostusta varten
     * @param kortit käsi
     * @return käden nimi
     */
    public static String tarkistaKäsi(ArrayList<Kortti> kortit) {
        int santut = 0;
        int olvit = 0;
        int karhut = 0;
        int alecoqit = 0;
        int lapparit = 0;
        int karjalat = 0;
        int olutoluet = 0;
        int kuparit = 0;
        for (Kortti kortti : kortit) {
            if (kortti.annaArvo() == 7) santut++;
            else if (kortti.annaArvo() == 6) olvit++;
            else if (kortti.annaArvo() == 5) karhut++;
            else if (kortti.annaArvo() == 4) alecoqit++;
            else if (kortti.annaArvo() == 3) lapparit++;
            else if (kortti.annaArvo() == 2) karjalat++;
            else if (kortti.annaArvo() == 1) olutoluet++;
            else if (kortti.annaArvo() == 0) kuparit++;
        }

        String käsi = "Paskaa";
        // Vitoset
        if (santut == 5) käsi = "Vitoset";
        else if (olvit == 5) käsi = "Vitoset";
        else if (karhut == 5) käsi = "Vitoset";
        else if (alecoqit == 5) käsi = "Vitoset";
        else if (lapparit == 5) käsi = "Vitoset";
        else if (karjalat == 5) käsi = "Vitoset";
        else if (olutoluet == 5) käsi = "Vitoset";
        else if (kuparit == 5) käsi = "Vitoset";

        // Neloset
        else if (santut == 4) käsi = "Neloset";
        else if (olvit == 4) käsi = "Neloset";
        else if (karhut == 4) käsi = "Neloset";
        else if (alecoqit == 4) käsi = "Neloset";
        else if (lapparit == 4) käsi = "Neloset";
        else if (karjalat == 4) käsi = "Neloset";
        else if (olutoluet == 4) käsi = "Neloset";
        else if (kuparit == 4) käsi = "Neloset";

        // Täyskäsi - Kolmoset
        else if (santut == 3) {
            if (olvit == 2) käsi = "Täyskäsi";
            else if (karhut == 2) käsi = "Täyskäsi";
            else if (alecoqit == 2) käsi = "Täyskäsi";
            else if (lapparit == 2) käsi = "Täyskäsi";
            else if (karjalat == 2) käsi = "Täyskäsi";
            else if (olutoluet == 2) käsi = "Täyskäsi";
            else if (kuparit == 2) käsi = "Täyskäsi";
            else käsi = "Kolmoset";
        }
        else if (olvit == 3) {
            if (santut == 2) käsi = "Täyskäsi";
            else if (karhut == 2) käsi = "Täyskäsi";
            else if (alecoqit == 2) käsi = "Täyskäsi";
            else if (lapparit == 2) käsi = "Täyskäsi";
            else if (karjalat == 2) käsi = "Täyskäsi";
            else if (olutoluet == 2) käsi = "Täyskäsi";
            else if (kuparit == 2) käsi = "Täyskäsi";
            else käsi = "Kolmoset";
        }
        else if (karhut == 3) {
            if (santut == 2) käsi = "Täyskäsi";
            else if (olvit == 2) käsi = "Täyskäsi";
            else if (alecoqit == 2) käsi = "Täyskäsi";
            else if (lapparit == 2) käsi = "Täyskäsi";
            else if (karjalat == 2) käsi = "Täyskäsi";
            else if (olutoluet == 2) käsi = "Täyskäsi";
            else if (kuparit == 2) käsi = "Täyskäsi";
            else käsi = "Kolmoset";
        }
        else if (alecoqit == 3) {
            if (santut == 2) käsi = "Täyskäsi";
            else if (olvit == 2) käsi = "Täyskäsi";
            else if (karhut == 2) käsi = "Täyskäsi";
            else if (lapparit == 2) käsi = "Täyskäsi";
            else if (karjalat == 2) käsi = "Täyskäsi";
            else if (olutoluet == 2) käsi = "Täyskäsi";
            else if (kuparit == 2) käsi = "Täyskäsi";
            else käsi = "Kolmoset";
        }
        else if (lapparit == 3) {
            if (santut == 2) käsi = "Täyskäsi";
            else if (olvit == 2) käsi = "Täyskäsi";
            else if (karhut == 2) käsi = "Täyskäsi";
            else if (alecoqit == 2) käsi = "Täyskäsi";
            else if (karjalat == 2) käsi = "Täyskäsi";
            else if (olutoluet == 2) käsi = "Täyskäsi";
            else if (kuparit == 2) käsi = "Täyskäsi";
            else käsi = "Kolmoset";
        }
        else if (karjalat == 3) {
            if (santut == 2) käsi = "Täyskäsi";
            else if (olvit == 2) käsi = "Täyskäsi";
            else if (karhut == 2) käsi = "Täyskäsi";
            else if (alecoqit == 2) käsi = "Täyskäsi";
            else if (lapparit == 2) käsi = "Täyskäsi";
            else if (olutoluet == 2) käsi = "Täyskäsi";
            else if (kuparit == 2) käsi = "Täyskäsi";
            else käsi = "Kolmoset";
        }
        else if (olutoluet == 3) {
            if (santut == 2) käsi = "Täyskäsi";
            else if (olvit == 2) käsi = "Täyskäsi";
            else if (karhut == 2) käsi = "Täyskäsi";
            else if (alecoqit == 2) käsi = "Täyskäsi";
            else if (lapparit == 2) käsi = "Täyskäsi";
            else if (karjalat == 2) käsi = "Täyskäsi";
            else if (kuparit == 2) käsi = "Täyskäsi";
            else käsi = "Kolmoset";
        }
        else if (kuparit == 3) {
            if (santut == 2) käsi = "Täyskäsi";
            else if (olvit == 2) käsi = "Täyskäsi";
            else if (karhut == 2) käsi = "Täyskäsi";
            else if (alecoqit == 2) käsi = "Täyskäsi";
            else if (lapparit == 2) käsi = "Täyskäsi";
            else if (karjalat == 2) käsi = "Täyskäsi";
            else if (olutoluet == 2) käsi = "Täyskäsi";
            else käsi = "Kolmoset";
        }

        // 2 Paria - 1 Pari
        else if (santut == 2) {
            if (olvit == 2) käsi = "2 Paria";
            else if (karhut == 2) käsi = "2 Paria";
            else if (alecoqit == 2) käsi = "2 Paria";
            else if (lapparit == 2) käsi = "2 Paria";
            else if (karjalat == 2) käsi = "2 Paria";
            else if (olutoluet == 2) käsi = "2 Paria";
            else if (kuparit == 2) käsi = "2 Paria";
            else käsi = "Pari";
        }
        else if (olvit == 2) {
            if (karhut == 2) käsi = "2 Paria";
            else if (alecoqit == 2) käsi = "2 Paria";
            else if (lapparit == 2) käsi = "2 Paria";
            else if (karjalat == 2) käsi = "2 Paria";
            else if (olutoluet == 2) käsi = "2 Paria";
            else if (kuparit == 2) käsi = "2 Paria";
            else käsi = "Pari";
        }
        else if (karhut == 2) {
            if (alecoqit == 2) käsi = "2 Paria";
            else if (lapparit == 2) käsi = "2 Paria";
            else if (karjalat == 2) käsi = "2 Paria";
            else if (olutoluet == 2) käsi = "2 Paria";
            else if (kuparit == 2) käsi = "2 Paria";
            else käsi = "Pari";
        }
        else if (alecoqit == 2) {
            if (lapparit == 2) käsi = "2 Paria";
            else if (karjalat == 2) käsi = "2 Paria";
            else if (olutoluet == 2) käsi = "2 Paria";
            else if (kuparit == 2) käsi = "2 Paria";
            else käsi = "Pari";
        }
        else if (lapparit == 2) {
            if (karjalat == 2) käsi = "2 Paria";
            else if (olutoluet == 2) käsi = "2 Paria";
            else if (kuparit == 2) käsi = "2 Paria";
            else käsi = "Pari";
        }
        else if (karjalat == 2) {
            if (olutoluet == 2) käsi = "2 Paria";
            else if (kuparit == 2) käsi = "2 Paria";
            else käsi = "Pari";
        }
        else if (olutoluet == 2) {
            if (kuparit == 2) käsi = "2 Paria";
            else käsi = "Pari";
        }
        else if (kuparit == 2) käsi = "Pari";

        return käsi;
    }

    public static int laskeJuomat(String käsiTyyppi) {
        switch (käsiTyyppi) {
            case "Vitoset": return 12;
            case "Neloset": return 8;
            case "Täyskäsi": return 6;
            case "Kolmoset": return 4;
            case "2 Paria": return 3;
            case "Pari": return 2;
            default: return 0;
        }
    }
}
