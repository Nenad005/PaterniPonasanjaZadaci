package observer.zadatak1;

import java.util.ArrayList;
import java.util.List;

/*
 * OBS-1 — Obaveštavanje prijavljenih posmatrača
 *
 * Oglasna tabla čuva rok i obaveštava sve prijavljene timove
 * kada se rok promeni. Rok se prosleđuje kroz metodu azuriraj().
 * Obaveštavanje ide redosledom prijavljivanja.
 * Tabla sme da zna samo za interfejs Observer, ne za konkretni Tim.
 *
 * Očekivani ispis:
 * Java tim: rok je 20.12.
 * VB tim: rok je 20.12.
 * Java tim: rok je 25.12.
 * VB tim: rok je 25.12.
 *
 * Menjaj samo mesta ...; program se do dopune ne kompajlira.
 * Nema duplih prijava, null posmatrača ni promena liste tokom obaveštavanja.
 *
 * Zašto dodavanje trećeg tima ne zahteva promenu klase OglasnaTabla?
 * Koje su uloge Subject, Observer i ConcreteObserver?
 */
public class Client {
    public static void main(String[] args) {
        OglasnaTabla tabla = new OglasnaTabla();
        Observer javaTim = new Tim("Java tim");
        Observer vbTim = new Tim("VB tim");
        tabla.dodaj(javaTim);
        tabla.dodaj(vbTim);
        tabla.postaviRok("20.12.");
        tabla.postaviRok("25.12.");
    }
}

interface Observer {
    void azuriraj(String rok);
}

class OglasnaTabla {
    private final List<Observer> posmatraci = new ArrayList<>();
    private String rok;

    void dodaj(Observer observer) {
        posmatraci.add(observer);
    }

    void postaviRok(String rok) {
        this.rok = rok;
        obavesti();
    }

    void obavesti() {
        for (Observer observer : posmatraci) {
            observer.azuriraj(rok);
        }
    }
}

class Tim implements Observer {
    String naziv;
    String zapamceniRok;

    Tim(String naziv) {
        this.naziv = naziv;
    }

    @Override
    public void azuriraj(String rok) {
        zapamceniRok = rok;
        System.out.println(naziv + ": rok je " + zapamceniRok);
    }
}
