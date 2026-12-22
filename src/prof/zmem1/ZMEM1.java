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
        ...
        System.out.println("Stanje: " + ct.vratiStanje());
    }
}

class Memento {
    ...

    void postaviStanje(String stanje) {
        ...
    }

    String uzmiStanje() {
        ...
    }
}

class Caretaker {
    Originator orig;
    ...

    Caretaker(Originator orig) {
        this.orig = orig;
    }

    void kreirajStanje(String stanje) {
        ...
    }

    void kreirajKopijuStanja() {
        ... = orig.kreirajMemento();
    }

    String vratiStanje() {
        return orig.vratiStanje();
    }

    void vratiKopijuStanja() {
        ...
    }
}

class Originator {
    String stanje;

    void kreirajStanje(String stanje) {
        this.stanje = stanje;
    }

    Memento kreirajMemento() {
        Memento mem = new Memento();
        ...
        return mem;
    }

    void postaviStanje(Memento mem) {
        ...
    }

    String vratiStanje() {
        return stanje;
    }
}
