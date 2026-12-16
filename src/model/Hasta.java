
package model;

import java.util.Objects;

public class Hasta {

    private int hastaNo;
    private String adSoyad;
    private int dogumYili;

    public Hasta(int hastaNo, String adSoyad, int dogumYili) {

        if (hastaNo < 100000 || hastaNo > 999999) {
            throw new IllegalArgumentException("Hasta numarası 6 haneli olmalıdır.");
        }

        if (adSoyad == null || adSoyad.trim().isEmpty()) {
            throw new IllegalArgumentException("Ad soyad boş olamaz.");
        }

        if (dogumYili < 1900 || dogumYili > 2026) {
            throw new IllegalArgumentException("Doğum yılı 1900-2026 arasında olmalıdır.");
        }

        this.hastaNo = hastaNo;
        this.adSoyad = adSoyad;
        this.dogumYili = dogumYili;
    }

    public int getHastaNo() {
        return hastaNo;
    }

    public String getAdSoyad() {
        return adSoyad;
    }

    public int getDogumYili() {
        return dogumYili;
    }

    @Override
    public boolean equals(Object nesne) {
        if (this == nesne) {
            return true;
        }

        if (nesne == null || getClass() != nesne.getClass()) {
            return false;
        }

        Hasta hasta = (Hasta) nesne;
        return hastaNo == hasta.hastaNo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hastaNo);
    }

    @Override
    public String toString() {
        return "Hasta No: " + hastaNo +
                ", Ad Soyad: " + adSoyad +
                ", Doğum Yılı: " + dogumYili;
    }
}
