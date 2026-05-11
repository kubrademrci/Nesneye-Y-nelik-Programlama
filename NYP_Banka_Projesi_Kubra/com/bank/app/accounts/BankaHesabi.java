package com.bank.app.accounts;

import java.util.Random;

/**
 * Tum banka hesaplari icin temel soyut sinif.
 */
public abstract class BankaHesabi {
    protected String iban;
    protected double bakiye;

    public BankaHesabi(double bakiye) {
        this.iban = "TR" + (new Random().nextLong(9000000000L) + 1000000000L);
        this.bakiye = bakiye;
    }

    public double getBakiye() { return bakiye; }
    public void setBakiye(double bakiye) { this.bakiye = bakiye; }
    public String getIban() { return iban; }
}