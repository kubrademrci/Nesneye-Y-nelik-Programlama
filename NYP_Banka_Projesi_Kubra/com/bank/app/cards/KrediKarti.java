package com.bank.app.cards;

import java.util.Random;

public class KrediKarti {
    private String kartNumarasi;
    private double limit;
    private double guncelBorc;

    public KrediKarti(double limit) {
        this.kartNumarasi = "4242 " + (new Random().nextInt(8999) + 1000) + " ....";
        this.limit = limit;
        this.guncelBorc = 0;
    }

    public double getGuncelBorc() { return guncelBorc; }
    public void setGuncelBorc(double borc) { this.guncelBorc = borc; }
    
    @Override
    public String toString() { return "Kart No: " + kartNumarasi + " | Borc: " + guncelBorc; }
}