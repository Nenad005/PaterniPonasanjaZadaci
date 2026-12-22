package templatemethod.ztm1;

import java.util.Random;

/*
 * ZTM1 — Template Method
 * Profesorov zadatak iz PDF-a, strane 11–12.
 * @author prof. dr Sinisa Vlajic (izvorni zadatak)
 *
 * "Sacuvaj pare, troseci ih": svako trošenje pokreće novu zaradu.
 * a) Radi se dok raspoloživi iznos ne bude veći od 0, bez troškova rada.
 * b) Radi se dok iznos ne bude za 50% veći od ukupnih troškova,
 *    bez troškova tokom rada.
 * c) Radi se dok iznos ne bude za 5% veći od ukupnih troškova,
 *    a tokom rada troši se polovina svake zarade.
 * Koristeći Template Method dopuniti kod na mestima ...
 *
 * Ispis je slučajan. Main pokreće Zarada1; za proveru ostalih
 * scenarija zasebno pokreni njihove trosi() metode.
 * VAŽNO: nejasnoća scenarija c) objašnjena je u PROFESOROVI_ZADACI.md.
 */
public class ZTM1 {
    public static void main(String[] args) {
        Zarada1 z3 = new Zarada1();
        z3.trosi();
    }
}

abstract class Trosenje {
    double iznos = 100;
    double zarada = 0;
    double trosak = 0;
    double sumaTrosak = 0;

    void trosi() {
        int brojac = 1;
        Random random = new Random();
        while (brojac < 100) {
            trosak = random.nextInt(50) + 1;
            iznos = iznos - trosak;
            sumaTrosak = sumaTrosak + trosak;
            System.out.println(brojac + ".: Tekuci trosak: " + trosak
                    + " Ukupni trosak:" + sumaTrosak + " Iznos:" + iznos);
            zaradi();
            brojac++;
        }
    }

    void trosi(double trosak1) {
        iznos = iznos - trosak1;
        sumaTrosak = sumaTrosak + trosak1;
        System.out.println("Tekuci trosak: " + trosak1
                + " Ukupni trosak:" + sumaTrosak + " Iznos:" + iznos);
        zaradi();
    }

    abstract void zaradi();
}

class Zarada1 extends Trosenje {
    @Override
    void zaradi() {
        Random random = new Random();
        int brojac = 1;
        while (iznos <= 0) {
            zarada = random.nextInt(50) + 1;
            iznos = iznos + zarada;
            System.out.println(brojac + ".: Tekuca zarada: " + zarada
                    + " Ukupni trosak:" + sumaTrosak + " Iznos:" + iznos);
            brojac++;
        }
    }
}

class Zarada2 extends Trosenje {
    @Override
    void zaradi() {
        Random random = new Random();
        int brojac = 1;
        while (iznos <= 1.5 * sumaTrosak) {
            zarada = random.nextInt(50) + 1;
            iznos = iznos + zarada;
            System.out.println(brojac + ".: Tekuca zarada: " + zarada
                    + " Ukupni trosak:" + sumaTrosak + " Iznos:" + iznos);
            brojac++;
        }
    }
}

class Zarada3 extends Trosenje {
    @Override
    void zaradi() {
        // Interpretacija nejasnog zahteva: prag važi za troškove
        // na POČETKU ovog poziva. Videti PROFESOROVI_ZADACI.md.
        double cilj = 1.05 * sumaTrosak;
        Random random = new Random();
        int brojac = 1;
        while (iznos <= cilj) {
            zarada = random.nextInt(50) + 1;
            iznos = iznos + zarada;
            double trosakRada = zarada / 2;
            iznos = iznos - trosakRada;
            sumaTrosak = sumaTrosak + trosakRada;
            System.out.println(brojac + ".: Tekuca zarada: " + zarada
                    + " Trosak rada:" + trosakRada
                    + " Ukupni trosak:" + sumaTrosak + " Iznos:" + iznos);
            brojac++;
        }
    }
}
