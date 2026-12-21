package memento.zadatak1;

/*
 * MEM-1 — Čuvanje i vraćanje prethodne ponude
 *
 * Ponuda čuva naziv i procenjeno trajanje u mesecima.
 * Uprava čuva snimak prve ponude, zatim menja ponudu i vraća snimak.
 * Snimak mora da zapamti OBA podatka i ne sme da se promeni
 * kada se promeni tekuća ponuda.
 * Uprava ne čita niti menja sadržaj snimka: samo ga čuva i vraća.
 * Ne menjaj vidljivost privatnih polja ili konstruktora.
 *
 * Očekivani ispis:
 * Prva ponuda: 6 mes.
 * Druga ponuda: 3 mes.
 * Prva ponuda: 6 mes.
 *
 * Menjaj samo mesta ...; program se do dopune ne kompajlira.
 * Ko je Originator, ko Memento, a ko Caretaker?
 * Zašto čuvanje samo reference na samu Ponuda instancu ne bi bilo snimak?
 */
public class Client {
    public static void main(String[] args) {
        Ponuda ponuda = new Ponuda();
        Uprava uprava = new Uprava(ponuda);
        ponuda.postavi("Prva ponuda", 6);
        System.out.println(ponuda.opis());
        uprava.sacuvaj();
        ponuda.postavi("Druga ponuda", 3);
        System.out.println(ponuda.opis());
        uprava.vrati();
        System.out.println(ponuda.opis());
    }
}

class Ponuda {
    private String naziv;
    private int meseci;

    void postavi(String naziv, int meseci) {
        this.naziv = naziv;
        this.meseci = meseci;
    }

    String opis() {
        return naziv + ": " + meseci + " mes.";
    }

    Snimak napraviSnimak() {
        return new Snimak(naziv, meseci);
    }

    void vratiSnimak(Snimak snimak) {
        naziv = snimak.naziv;
        meseci = snimak.meseci;
    }

    static final class Snimak {
        private final String naziv;
        private final int meseci;

        private Snimak(String naziv, int meseci) {
            this.naziv = naziv;
            this.meseci = meseci;
        }
    }
}

class Uprava {
    Ponuda ponuda;
    Ponuda.Snimak snimak;

    Uprava(Ponuda ponuda) {
        this.ponuda = ponuda;
    }

    void sacuvaj() {
        snimak = ponuda.napraviSnimak();
    }

    void vrati() {
        ponuda.vratiSnimak(snimak);
    }
}
