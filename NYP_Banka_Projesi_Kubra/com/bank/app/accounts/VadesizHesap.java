package com.bank.app.accounts;

import com.bank.app.cards.KrediKarti;

public class VadesizHesap extends BankaHesabi {
    public VadesizHesap(double bakiye) { super(bakiye); }

    public void paraTransferi(BankaHesabi alici, double miktar) {
        if (this.bakiye >= miktar) {
            this.bakiye -= miktar;
            alici.setBakiye(alici.getBakiye() + miktar);
            System.out.println("ISLEM: " + miktar + " TL transfer edildi.");
        } else {
            System.out.println("HATA: Yetersiz bakiye.");
        }
    }

    public void krediKartiBorcOdeme(KrediKarti kart, double miktar) {
        if (this.bakiye >= miktar) {
            this.bakiye -= miktar;
            kart.setGuncelBorc(kart.getGuncelBorc() - miktar);
            System.out.println("ISLEM: Kart borcu odendi.");
        }
    }
}