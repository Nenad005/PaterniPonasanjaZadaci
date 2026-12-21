package observer.zadatak2;

import java.util.ArrayList;
import java.util.List;

/*
 * OBS-2 — Čitanje stanja i odjavljivanje posmatrača
 *
 * Komisija čuva datum. Posle promene datuma obaveštava prijavljene
 * timove pozivom azuriraj(), bez prosleđivanja datuma kao argumenta.
 * Svaki tim sam čita novi datum od komisije i pamti ga.
 * Posle odjave, VB tim više ne dobija obaveštenja.
 *
 * Očekivani ispis:
 * Java tim: 20.12.
 * VB tim: 20.12.
 * Java tim: 28.12.
 * VB pamti: 20.12.
 *
 * Menjaj samo mesta ...; program se do dopune ne kompajlira.
 * Obaveštavanje ide redosledom prijavljivanja. Nema duplih prijava,
 * null posmatrača ni promena liste tokom obaveštavanja.
 *
 * Zašto VB tim posle odjave pamti stari datum?
 * Po čemu se prenos stanja razlikuje od OBS-1 (push/pull)?
 */
public class Client {
    public static void main(String[] args) {
        Komisija komisija = new Komisija();
        Tim javaTim = new Tim("Java tim", komisija);
        Tim vbTim = new Tim("VB tim", komisija);
        komisija.dodaj(javaTim);
        komisija.dodaj(vbTim);
        komisija.postaviDatum("20.12.");
        komisija.izbaci(vbTim);
        komisija.postaviDatum("28.12.");
        System.out.println("VB pamti: " + vbTim.vratiZapamceniDatum());
    }
}

interface Observer {
    void azuriraj();
}

class Komisija {
    private final List<Observer> posmatraci = new ArrayList<>();
    private String datum;

    void dodaj(Observer observer) {
        posmatraci.add(observer);
    }

    void izbaci(Observer observer) {
        posmatraci.remove(observer);
    }

    String vratiDatum() {
        return datum;
    }

    void postaviDatum(String datum) {
        this.datum = datum;
        for (Observer observer : posmatraci) {
            observer.azuriraj();
        }
    }
}

class Tim implements Observer {
    String naziv;
    Komisija komisija;
    String zapamceniDatum;

    Tim(String naziv, Komisija komisija) {
        this.naziv = naziv;
        this.komisija = komisija;
    }

    @Override
    public void azuriraj() {
        zapamceniDatum = komisija.vratiDatum();
        System.out.println(naziv + ": " + zapamceniDatum);
    }

    String vratiZapamceniDatum() {
        return zapamceniDatum;
    }
}
