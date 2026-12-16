
import model.Bolum;
import model.Hasta;
import model.Randevu;
import model.RandevuDurumu;
import siralama.SaateGoreKarsilastirici;
import siralama.BolumVeSaateGoreKarsilastirici;
import yapi.Kuyruk;ok
import yapi.Yardimci;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        System.out.println("BPR217 Ödev 4 | Berrak Su Özcan | 250053422");

        Poliklinik poliklinik = new Poliklinik();

        // 1. Bölümleri yazdırma
        System.out.println("\n--- POLİKLİNİK BÖLÜMLERİ ---");

        for (Bolum bolum : Bolum.values()) {
            System.out.println(
                    bolum + " - " + bolum.getMuayeneDakikasi() + " dakika"
            );
        }

        // 2. Hasta kayıtları
        System.out.println("\n--- HASTA KAYITLARI ---");

        List<Hasta> hastaListesi = new ArrayList<>();

        Hasta hasta1 = new Hasta(100001, "Ahmet Yılmaz", 1998);
        Hasta hasta2 = new Hasta(100002, "Ayşe Demir", 2000);
        Hasta hasta3 = new Hasta(100003, "Mehmet Kaya", 1995);
        Hasta hasta4 = new Hasta(100004, "Zeynep Arslan", 2002);
        Hasta hasta5 = new Hasta(100005, "Ali Çelik", 1990);
        Hasta hasta6 = new Hasta(100006, "Elif Şahin", 2001);

        hastaListesi.add(hasta1);
        hastaListesi.add(hasta2);
        hastaListesi.add(hasta3);
        hastaListesi.add(hasta4);
        hastaListesi.add(hasta5);
        hastaListesi.add(hasta6);

        for (Hasta hasta : hastaListesi) {
            poliklinik.hastaKaydet(hasta);
            System.out.println(hasta);
        }

        Hasta tekrarHasta = new Hasta(100001, "Ahmet Yılmaz", 1998);

        System.out.println(
                "\nAynı hasta numarasıyla kayıt sonucu: "
                        + poliklinik.hastaKaydet(tekrarHasta)
        );

        System.out.println(
                "Kayıtlı hasta sayısı: "
                        + poliklinik.getKayitliHastalar().size()
        );

        // 3. Randevu oluşturma
        System.out.println("\n--- RANDEVU OLUŞTURMA ---");

        poliklinik.randevuOlustur(hasta1, Bolum.DAHILIYE, "09:00");
        poliklinik.randevuOlustur(hasta2, Bolum.DAHILIYE, "09:15");
        poliklinik.randevuOlustur(hasta3, Bolum.DAHILIYE, "09:30");

        poliklinik.randevuOlustur(hasta4, Bolum.GOZ, "10:00");
        poliklinik.randevuOlustur(hasta5, Bolum.GOZ, "10:15");
        poliklinik.randevuOlustur(hasta6, Bolum.GOZ, "10:30");

        poliklinik.randevuOlustur(hasta1, Bolum.ORTOPEDI, "11:00");
        poliklinik.randevuOlustur(hasta2, Bolum.ORTOPEDI, "11:20");
        poliklinik.randevuOlustur(hasta3, Bolum.ORTOPEDI, "11:40");
        poliklinik.randevuOlustur(hasta4, Bolum.KBB, "12:00");

        System.out.println("Toplam 10 randevu oluşturuldu.");

        try {
            Hasta kayitsizHasta = new Hasta(100099, "Deneme Hasta", 1999);
            poliklinik.randevuOlustur(
                    kayitsizHasta, Bolum.DAHILIYE, "13:00"
            );
        } catch (IllegalArgumentException hata) {
            System.out.println("Beklenen hata: " + hata.getMessage());
        }

        // 4. İlk istatistikler
        System.out.println("\n--- İLK BEKLEYEN HASTA İSTATİSTİKLERİ ---");

        Map<Bolum, Integer> bekleyenSayilari =
                poliklinik.bolumBazindaBekleyenSayisi();

        for (Bolum bolum : Bolum.values()) {
            System.out.println(
                    bolum + ": " + bekleyenSayilari.get(bolum)
                            + " hasta bekliyor."
            );

            System.out.println(
                    "Tahmini bekleme süresi: "
                            + poliklinik.tahminiBeklemeDakikasi(bolum)
                            + " dakika."
            );
        }

        System.out.println(
                "En kalabalık bölüm: " + poliklinik.enKalabalikBolum()
        );

        // 5. İki bölümden hasta çağırma
        System.out.println("\n--- HASTA ÇAĞIRMA ---");

        Randevu cagrilanRandevu1 =
                poliklinik.siradakiniCagir(Bolum.DAHILIYE);

        Randevu cagrilanRandevu2 =
                poliklinik.siradakiniCagir(Bolum.GOZ);

        // 6. Randevu durumlarını güncelleme
        System.out.println("\n--- RANDEVU DURUM GÜNCELLEME ---");

        cagrilanRandevu1.durumGuncelle(RandevuDurumu.TAMAMLANDI);
        cagrilanRandevu2.durumGuncelle(RandevuDurumu.GELMEDI);

        System.out.println("Birinci randevu TAMAMLANDI yapıldı.");
        System.out.println("İkinci randevu GELMEDI yapıldı.");

        try {
            cagrilanRandevu1.durumGuncelle(RandevuDurumu.BEKLIYOR);
        } catch (IllegalStateException hata) {
            System.out.println("Beklenen hata: " + hata.getMessage());
        }

        // 7. Güncel istatistikler
        System.out.println("\n--- GÜNCEL BEKLEYEN HASTA İSTATİSTİKLERİ ---");

        bekleyenSayilari = poliklinik.bolumBazindaBekleyenSayisi();

        for (Bolum bolum : Bolum.values()) {
            System.out.println(
                    bolum + ": " + bekleyenSayilari.get(bolum)
                            + " hasta bekliyor."
            );

            System.out.println(
                    "Tahmini bekleme süresi: "
                            + poliklinik.tahminiBeklemeDakikasi(bolum)
                            + " dakika."
            );
        }

        System.out.println(
                "En kalabalık bölüm: " + poliklinik.enKalabalikBolum()
        );

        // 8. Randevuları saate göre sıralama
        System.out.println("\n--- SAATE GÖRE SIRALAMA ---");

        poliklinik.randevulariSiraliYazdir(
                new SaateGoreKarsilastirici()
        );

        // 9. Randevuları bölüm ve saate göre sıralama
        System.out.println("\n--- BÖLÜM VE SAATE GÖRE SIRALAMA ---");

        poliklinik.randevulariSiraliYazdir(
                new BolumVeSaateGoreKarsilastirici()
        );

        // 10. Generic liste yazdırma
        System.out.println("\n--- GENERIC HASTA LİSTESİ ---");

        Yardimci.listeyiYazdir("Hastalar", hastaListesi);

        System.out.println("\n--- GENERIC RANDEVU LİSTESİ ---");

        List<Randevu> randevuListesi = poliklinik.getRandevular();

        Yardimci.listeyiYazdir("Randevular", randevuListesi);
        Kuyruk<Randevu> randevuKuyrugu = new Kuyruk<>();


    }
}
