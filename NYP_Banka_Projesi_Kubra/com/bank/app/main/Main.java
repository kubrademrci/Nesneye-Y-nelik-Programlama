package com.bank.app.main;

import com.bank.app.people.*;
import com.bank.app.accounts.*;
import com.bank.app.cards.KrediKarti;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Banka Uygulamasi Baslatiliyor ---\n");

        // Musteri ve Personel Olusturma
        Musteri m1 = new Musteri("Kubra", "Demir", "kubra@btu.edu.tr", "555123");
        System.out.println("Musteri Olusturuldu: " + m1);

        // Hesap Acma ve Para Islemleri
        m1.hesapEkle("Vadesiz");
        VadesizHesap vadesiz = (VadesizHesap) m1.getHesaplar().get(0);
        vadesiz.setBakiye(1000);
        
        m1.hesapEkle("Yatirim");
        YatirimHesabi yatirim = (YatirimHesabi) m1.getHesaplar().get(1);
        
        // Para Transferi
        vadesiz.paraTransferi(yatirim, 300);
        
        // Kredi Karti
        m1.krediKartiEkle(5000);
        KrediKarti kart = m1.getKrediKartlari().get(0);
        kart.setGuncelBorc(100);
        
        // Borc Odeme
        vadesiz.krediKartiBorcOdeme(kart, 100);

        // Hesap Silme (Sartli)
        m1.hesapSil(yatirim); // Bakiyesi oldugu icin uyari vermeli

        System.out.println("\n--- Test Tamamlandi ---");
    }
}