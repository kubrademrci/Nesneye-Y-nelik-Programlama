package com.bank.app.people;

/**
 * Banka sistemindeki tum kisiler icin temel soyut sinif.
 */
public abstract class Kisi {
    protected String ad;
    protected String soyad;
    protected String email;
    protected String telefonNumarasi;

    public Kisi(String ad, String soyad, String email, String telefonNumarasi) {
        this.ad = ad;
        this.soyad = soyad;
        this.email = email;
        this.telefonNumarasi = telefonNumarasi;
    }

    @Override
    public String toString() {
        return ad + " " + soyad + " (" + email + ")";
    }
}