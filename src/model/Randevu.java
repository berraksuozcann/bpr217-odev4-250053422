
package model;

public class Randevu {

    private Hasta hasta;
    private Bolum bolum;
    private String saat;
    private RandevuDurumu durum;

    public Randevu(Hasta hasta, Bolum bolum, String saat) {

        if (hasta == null || bolum == null) {
            throw new IllegalArgumentException("Hasta ve bölüm boş olamaz.");
        }

        if (saat == null || !saat.matches("\\d{2}:\\d{2}")) {
            throw new IllegalArgumentException("Saat HH:mm biçiminde olmalıdır.");
        }

        int saatDegeri = Integer.parseInt(saat.substring(0, 2));
        int dakikaDegeri = Integer.parseInt(saat.substring(3, 5));

        if (saatDegeri > 23 || dakikaDegeri > 59) {
            throw new IllegalArgumentException("Geçersiz saat değeri.");
        }

        this.hasta = hasta;
        this.bolum = bolum;
        this.saat = saat;
        this.durum = RandevuDurumu.BEKLIYOR;
    }

    public Hasta getHasta() {
        return hasta;
    }

    public Bolum getBolum() {
        return bolum;
    }

    public String getSaat() {
        return saat;
    }

    public RandevuDurumu getDurum() {
        return durum;
    }

    public void durumGuncelle(RandevuDurumu yeniDurum) {

        if (durum.kapandiMi()) {
            throw new IllegalStateException(
                    "Kapanmış randevunun durumu değiştirilemez."
            );
        }

        this.durum = yeniDurum;
    }

    @Override
    public String toString() {
        return "Randevu{" +
                "Hasta=" + hasta.getAdSoyad() +
                ", Bölüm=" + bolum +
                ", Saat='" + saat + '\'' +
                ", Durum=" + durum +
                '}';
    }
}
