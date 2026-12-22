package prof.zmem1;

/*
 * prof-ZMEM1 — Memento
 * Profesorov zadatak iz PDF-a, strana 13.
 * Dopuniti mesta ... kako bi se dobio ispis:
 * Stanje: prvo stanje
 * Stanje: drugo stanje
 * Stanje: prvo stanje
 *
 * Main je izdvojen iz Caretaker-a u javnu klasu ZMEM1
 * radi jednostavnog Run File pokretanja. Uloge i praznine su zadržane.
 */
public class ZMEM1 {
    public static void main(String[] args) {
        Originator or = new Originator();
        Caretaker ct = new Caretaker(or);
        ct.kreirajStanje("prvo stanje");
        ct.kreirajKopijuStanja();
        System.out.println("Stanje: " + ct.vratiStanje());
        ct.kreirajStanje("drugo stanje");
        System.out.println("Stanje: " + ct.vratiStanje());
        ct.vratiKopijuStanja();
        System.out.println("Stanje: " + ct.vratiStanje());
    }
}

class Memento {
    private String stanje;

    void postaviStanje(String stanje) {
        this.stanje = stanje;
    }

    String uzmiStanje() {
        return stanje;
    }
}

class Caretaker {
    Originator orig;
    Memento kopija;

    Caretaker(Originator orig) {
        this.orig = orig;
    }

    void kreirajStanje(String stanje) {
        orig.kreirajStanje(stanje);
    }

    void kreirajKopijuStanja() {
        kopija = orig.kreirajMemento();
    }

    String vratiStanje() {
        return orig.vratiStanje();
    }

    void vratiKopijuStanja() {
        orig.postaviStanje(kopija);
    }
}

class Originator {
    String stanje;

    void kreirajStanje(String stanje) {
        this.stanje = stanje;
    }

    Memento kreirajMemento() {
        Memento mem = new Memento();
        mem.postaviStanje(stanje);
        return mem;
    }

    void postaviStanje(Memento mem) {
        stanje = mem.uzmiStanje();
    }

    String vratiStanje() {
        return stanje;
    }
}
