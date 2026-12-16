
import model.Bolum;
import model.Hasta;
import model.Randevu;
import model.RandevuDurumu;
import yapi.Kuyruk;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Comparator;

public class Poliklinik {

    private Set<Hasta> kayitliHastalar = new HashSet<>();
    private List<Randevu> randevular = new ArrayList<>();
    private Map<Bolum, Kuyruk<Randevu>> bekleyenler = new HashMap<>();

    public boolean hastaKaydet(Hasta hasta) {
        return kayitliHastalar.add(hasta);
    }

    public Randevu randevuOlustur(Hasta hasta, Bolum bolum, String saat) {

        if (!kayitliHastalar.contains(hasta)) {
            throw new IllegalArgumentException(
                    "Hasta kayıtlı değil!"
            );
        }

        Randevu yeniRandevu = new Randevu(hasta, bolum, saat);

        randevular.add(yeniRandevu);

        if (!bekleyenler.containsKey(bolum)) {
            bekleyenler.put(bolum, new Kuyruk<Randevu>());
        }

        bekleyenler.get(bolum).ekle(yeniRandevu);

        return yeniRandevu;
    }

    public Randevu siradakiniCagir(Bolum bolum) {

        if (!bekleyenler.containsKey(bolum)
                || bekleyenler.get(bolum).bosMu()) {

            System.out.println(
                    bolum + " bölümünde bekleyen hasta yok."
            );

            return null;
        }

        Randevu randevu = bekleyenler.get(bolum).siradakiniAl();

        randevu.durumGuncelle(RandevuDurumu.MUAYENEDE);

        System.out.println(
                "Çağrılan hasta: " + randevu.getHasta().getAdSoyad()
        );

        return randevu;
    }

    public Map<Bolum, Integer> bolumBazindaBekleyenSayisi() {

        Map<Bolum, Integer> sayilar = new HashMap<>();

        for (Bolum bolum : Bolum.values()) {

            if (bekleyenler.containsKey(bolum)) {
                sayilar.put(bolum, bekleyenler.get(bolum).boyut());
            } else {
                sayilar.put(bolum, 0);
            }
        }

        return sayilar;
    }

    public Bolum enKalabalikBolum() {

        Map<Bolum, Integer> sayilar = bolumBazindaBekleyenSayisi();

        Bolum enKalabalik = null;
        int enYuksekSayi = 0;

        for (Bolum bolum : Bolum.values()) {

            int bekleyenSayisi = sayilar.get(bolum);

            if (bekleyenSayisi > enYuksekSayi) {
                enYuksekSayi = bekleyenSayisi;
                enKalabalik = bolum;
            }
        }

        return enKalabalik;
    }

    public int tahminiBeklemeDakikasi(Bolum bolum) {

        if (!bekleyenler.containsKey(bolum)) {
            return 0;
        }

        int bekleyenSayisi = bekleyenler.get(bolum).boyut();

        return bekleyenSayisi * bolum.getMuayeneDakikasi();
    }

    public void randevulariSiraliYazdir(
            Comparator<Randevu> karsilastirici) {

        List<Randevu> kopya = new ArrayList<>(randevular);

        kopya.sort(karsilastirici);

        for (Randevu randevu : kopya) {
            System.out.println(randevu);
        }
    }

    public List<Randevu> getRandevular() {
        return new ArrayList<>(randevular);
    }

    public Set<Hasta> getKayitliHastalar() {
        return new HashSet<>(kayitliHastalar);
    }
}

