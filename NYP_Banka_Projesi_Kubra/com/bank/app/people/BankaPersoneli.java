package com.bank.app.people;

import java.util.ArrayList;
import java.util.Random;

/**
 * Banka personelini temsil eden sinif.
 */
public class BankaPersoneli extends Kisi {
    private String personelID;
    private ArrayList<Musteri> musteriler;

    public BankaPersoneli(String ad, String soyad, String email, String telefonNumarasi) {
        super(ad, soyad, email, telefonNumarasi);
        this.personelID = "P" + (new Random().nextInt(9000) + 1000);
        this.musteriler = new ArrayList<>();
    }

    public void musteriEkle(Musteri m) { musteriler.add(m); }
    public ArrayList<Musteri> getMusteriler() { return musteriler; }
}