
package siralama;

import model.Randevu;
import java.util.Comparator;

public class BolumVeSaateGoreKarsilastirici implements Comparator<Randevu> {

    @Override
    public int compare(Randevu birinci, Randevu ikinci) {

        int bolumKarsilastirma =
                birinci.getBolum().compareTo(ikinci.getBolum());

        if (bolumKarsilastirma != 0) {
            return bolumKarsilastirma;
        }

        return birinci.getSaat().compareTo(ikinci.getSaat());
    }
}
