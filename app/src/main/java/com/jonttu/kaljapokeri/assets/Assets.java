package com.jonttu.kaljapokeri.assets;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaPlayer;

import com.jonttu.kaljapokeri.grafiikat.NeliöModel;
import com.jonttu.kaljapokeri.grafiikat.Tekstuuri;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;

public class Assets {
    private static NeliöModel mSquare;
    public static int textureCount = 0;
    public static final float[] vPMatrix = new float[16];
    public static final float[] projectionMatrix = new float[16];
    public static final float[] viewMatrix = new float[16];

    private static final HashMap<String, Bitmap> bitmapit = new HashMap<>();
    private static final HashMap<String, MediaPlayer> musat = new HashMap<>();
    private static final HashMap<String, MediaPlayer> äänet = new HashMap<>();
    public static Tekstuuri testiTekstuuri;
    public static Tekstuuri taustaTekstuuri, yläKuvaTekstuuri;
    public static Tekstuuri käsiArvoTaulukkoTekstuuri, kaljaArvoTaulukkoTekstuuri, voittoTaulukkoTekstuuri, juomaTaulukkoTekstuuri;
    public static Tekstuuri pidäNappiTekstuuri, vaihtoNappiTekstuuri, uudelleenNappiTekstuuri;
    public static Tekstuuri voititTekstuuri, hävisitTekstuuri, tasapeliTekstuuri;
    public static Tekstuuri lopetusPohjaTekstuuri;
    public static Tekstuuri korttiSelkäTekstuuri;
    public static Tekstuuri kaljaSandelsTekstuuri, kaljaOlviTekstuuri, kaljaKarhuTekstuuri, kaljaAlecoqTekstuuri, kaljaLapinkultaTekstuuri, kaljaKarjalaTekstuuri, kaljaOlutTekstuuri, kaljaKupariTekstuuri;

    /**
     * Tän vois varmaan tehdä paremmin mutta se toimii joten älä koske!
     */
    public static void createAssets(Context context) {
        mSquare = new NeliöModel();

        bitmapit.put("testi", getBitmapFromAsset(context, "kuvat/testi_bitmap.png"));
        bitmapit.put("tausta", getBitmapFromAsset(context, "kuvat/tausta.png"));
        bitmapit.put("yläkuva", getBitmapFromAsset(context, "kuvat/vihollinen.jpg"));
        bitmapit.put("pidä_nappi", getBitmapFromAsset(context, "kuvat2/ui/pidä_nappi.png"));
        bitmapit.put("vaihda_nappi", getBitmapFromAsset(context, "kuvat2/ui/vaihda_nappi.png"));
        bitmapit.put("uudelleen_nappi", getBitmapFromAsset(context, "kuvat2/ui/uudelleen_nappi.png"));
        bitmapit.put("käsi_arvo_taulukko", getBitmapFromAsset(context, "kuvat2/taulukot/käsi_arvo_taulukko.png"));
        bitmapit.put("kalja_arvo_taulukko", getBitmapFromAsset(context, "kuvat2/taulukot/kalja_arvo_taulukko.png"));
        bitmapit.put("voittotaulukko", getBitmapFromAsset(context, "kuvat2/taulukot/voittotaulukko.png"));
        bitmapit.put("juomataulukko", getBitmapFromAsset(context, "kuvat2/taulukot/juomataulukko.png"));
        bitmapit.put("teksti_voitto", getBitmapFromAsset(context, "kuvat2/lopetukset/teksti_voitto.png"));
        bitmapit.put("teksti_häviö", getBitmapFromAsset(context, "kuvat2/lopetukset/teksti_häviö.png"));
        bitmapit.put("teksti_tasapeli", getBitmapFromAsset(context, "kuvat2/lopetukset/teksti_tasapeli.png"));
        bitmapit.put("kortti_selkä", getBitmapFromAsset(context, "kuvat/kortti_selkä.png"));
        bitmapit.put("lopetus_pohja", getBitmapFromAsset(context, "kuvat2/lopetukset/lopetus_pohja.png"));
        bitmapit.put("kalja_sandels", getBitmapFromAsset(context, "kuvat2/kaljat/sandels.png"));
        bitmapit.put("kalja_olvi", getBitmapFromAsset(context, "kuvat2/kaljat/olvi.png"));
        bitmapit.put("kalja_karhu", getBitmapFromAsset(context, "kuvat2/kaljat/karhu.png"));
        bitmapit.put("kalja_ale_coq", getBitmapFromAsset(context, "kuvat2/kaljat/ale_coq.png"));
        bitmapit.put("kalja_lapin_kulta", getBitmapFromAsset(context, "kuvat2/kaljat/lapin_kulta.png"));
        bitmapit.put("kalja_karjala", getBitmapFromAsset(context, "kuvat2/kaljat/karjala.png"));
        bitmapit.put("kalja_olut_olut", getBitmapFromAsset(context, "kuvat2/kaljat/olut_olut.png"));
        bitmapit.put("kalja_rainbow_lager", getBitmapFromAsset(context, "kuvat2/kaljat/rainbow_lager.png"));

        musat.put("kaljapokeri", getMediaFromAsset(context, "äänet/musat/kaljapokeri.ogg", true, 0.5f));

        äänet.put("kortti", getMediaFromAsset(context, "äänet/sfx/kortti.wav", false, 0.7f));
        äänet.put("valitse", getMediaFromAsset(context, "äänet/sfx/valitse.wav", false, 0.7f));
        äänet.put("poista_valinta", getMediaFromAsset(context, "äänet/sfx/poista_valinta.wav", false, 0.7f));
        äänet.put("tölkki0", getMediaFromAsset(context, "äänet/sfx/tölkki0.mp3", false, 1f));
        äänet.put("tölkki1", getMediaFromAsset(context, "äänet/sfx/tölkki1.mp3", false, 1f));
        äänet.put("tölkki2", getMediaFromAsset(context, "äänet/sfx/tölkki2.mp3", false, 1f));
        äänet.put("tölkki3", getMediaFromAsset(context, "äänet/sfx/tölkki3.mp3", false, 1f));
        äänet.put("tölkki4", getMediaFromAsset(context, "äänet/sfx/tölkki4.mp3", false, 1f));
        äänet.put("tölkki5", getMediaFromAsset(context, "äänet/sfx/tölkki5.mp3", false, 1f));
        äänet.put("tölkki6", getMediaFromAsset(context, "äänet/sfx/tölkki6.mp3", false, 1f));
        äänet.put("tölkki7", getMediaFromAsset(context, "äänet/sfx/tölkki7.mp3", false, 1f));
    }

    /**
     * Varmaan ei tarvis olla kahta listaa kuva-asseteille mutta menkööt näin toistaiseksi
     */
    public static void createTextures() {
        testiTekstuuri = new Tekstuuri(bitmapit.get("testi"));
        taustaTekstuuri = new Tekstuuri(bitmapit.get("tausta"));
        yläKuvaTekstuuri = new Tekstuuri(bitmapit.get("yläkuva"));
        käsiArvoTaulukkoTekstuuri = new Tekstuuri(bitmapit.get("käsi_arvo_taulukko"));
        kaljaArvoTaulukkoTekstuuri = new Tekstuuri(bitmapit.get("kalja_arvo_taulukko"));
        voittoTaulukkoTekstuuri = new Tekstuuri(bitmapit.get("voittotaulukko"));
        juomaTaulukkoTekstuuri = new Tekstuuri(bitmapit.get("juomataulukko"));
        pidäNappiTekstuuri = new Tekstuuri(bitmapit.get("pidä_nappi"));
        vaihtoNappiTekstuuri = new Tekstuuri(bitmapit.get("vaihda_nappi"));
        uudelleenNappiTekstuuri = new Tekstuuri(bitmapit.get("uudelleen_nappi"));
        voititTekstuuri = new Tekstuuri(bitmapit.get("teksti_voitto"));
        hävisitTekstuuri = new Tekstuuri(bitmapit.get("teksti_häviö"));
        tasapeliTekstuuri = new Tekstuuri(bitmapit.get("teksti_tasapeli"));
        lopetusPohjaTekstuuri = new Tekstuuri(bitmapit.get("lopetus_pohja"));
        korttiSelkäTekstuuri = new Tekstuuri(bitmapit.get("kortti_selkä"));
        kaljaSandelsTekstuuri = new Tekstuuri(bitmapit.get("kalja_sandels"));
        kaljaOlviTekstuuri = new Tekstuuri(bitmapit.get("kalja_olvi"));
        kaljaKarhuTekstuuri = new Tekstuuri(bitmapit.get("kalja_karhu"));
        kaljaAlecoqTekstuuri = new Tekstuuri(bitmapit.get("kalja_ale_coq"));
        kaljaLapinkultaTekstuuri = new Tekstuuri(bitmapit.get("kalja_lapin_kulta"));
        kaljaKarjalaTekstuuri = new Tekstuuri(bitmapit.get("kalja_karjala"));
        kaljaOlutTekstuuri = new Tekstuuri(bitmapit.get("kalja_olut_olut"));
        kaljaKupariTekstuuri = new Tekstuuri(bitmapit.get("kalja_rainbow_lager"));
    }

    public static Bitmap annaTekstuuri(String nimi) {
        return bitmapit.get(nimi);
    }
    public static MediaPlayer annaMusa(String nimi) {
        return musat.get(nimi);
    }
    public static MediaPlayer annaÄäni(String nimi) {
        return äänet.get(nimi);
    }

    private static Bitmap getBitmapFromAsset(Context context, String filePath) {
        AssetManager assetManager = context.getAssets();
        InputStream istr;
        Bitmap bitmap = null;
        try {
            istr = assetManager.open(filePath);
            bitmap = BitmapFactory.decodeStream(istr);
        }
        catch (IOException e) {
            e.printStackTrace();
        }

        return bitmap;
    }

    private static MediaPlayer getMediaFromAsset(Context context, String filePath, boolean loop, float volume) {
        try {
            AssetFileDescriptor descriptor = context.getAssets().openFd(filePath);
            MediaPlayer player = new MediaPlayer();

            long start = descriptor.getStartOffset();
            long end = descriptor.getLength();

            player.setDataSource(descriptor.getFileDescriptor(), start, end);
            player.setLooping(loop);
            player.prepare();

            player.setVolume(volume, volume);
            return player;
        }
        catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }


    public static NeliöModel annaNeliöModel() {
        return mSquare;
    }
}
