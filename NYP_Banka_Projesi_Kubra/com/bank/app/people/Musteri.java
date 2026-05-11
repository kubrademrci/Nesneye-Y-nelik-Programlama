package com.bank.app.people;

import com.bank.app.accounts.*;
import com.bank.app.cards.KrediKarti;
import java.util.ArrayList;
import java.util.Random;

/**
 * Banka musterilerini temsil eden sinif.
 */
public class Musteri extends Kisi {
    private String musteriNumarasi;
    private ArrayList<BankaHesabi> hesaplar;
    private ArrayList<KrediKarti> krediKartlari;

    public Musteri(String ad, String soyad, String email, String telefonNumarasi) {
        super(ad, soyad, email, telefonNumarasi);
        this.musteriNumarasi = String.valueOf(new Random().nextInt(900000) + 100000);
        this.hesaplar = new ArrayList<>();
        this.krediKartlari = new ArrayList<>();
    }

    public void hesapEkle(String hesapTuru) {
        if (hesapTuru.equalsIgnoreCase("Vadesiz")) {
            hesaplar.add(new VadesizHesap(0));
        } else {
            hesaplar.add(new YatirimHesabi(0));
        }
    }

    public void krediKartiEkle(double limit) {
        krediKartlari.add(new KrediKarti(limit));
    }

    public void hesapSil(BankaHesabi hesap) {
        if (hesap.getBakiye() > 0) {
            System.out.println("UYARI: Lutfen oncelikle bakiyenizi baska bir hesaba aktariniz.");
        } else {
            hesaplar.remove(hesap);
            System.out.println("BILGI: Hesap basariyla silindi.");
        }
    }

    public void krediKartiSil(KrediKarti kart) {
        if (kart.getGuncelBorc() > 0) {
            System.out.println("UYARI: Lutfen oncelikle borc odemesi yapiniz.");
        } else {
            krediKartlari.remove(kart);
            System.out.println("BILGI: Kredi karti iptal edildi.");
        }
    }

    public ArrayList<BankaHesabi> getHesaplar() { return hesaplar; }
    public ArrayList<KrediKarti> getKrediKartlari() { return krediKartlari; }
}