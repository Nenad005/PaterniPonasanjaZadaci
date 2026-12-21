package mediator.zadatak2;

/*
 * MED-2 — Posrednik između komponenti forme (bez GUI-ja)
 *
 * Dugme prijavljuje klik posredniku, bez direktnog pristupa polju
 * ili poruci. Dijalog čita polje i menja poruku:
 * ako je ime prazno, poruka je "Unesi ime.";
 * inače je "Zdravo, <ime>!".
 * Poruka se ispisuje samo u Poruka.prikazi().
 * Nema null vrednosti; ime proveravaj posle trim().
 * Komponente ne smeju da imaju reference jedna na drugu.
 *
 * Očekivani ispis:
 * Unesi ime.
 * Zdravo, Ana!
 *
 * Menjaj samo mesta ...; program se do dopune ne kompajlira.
 * Gde je pravilo saradnje između dugmeta, polja i poruke?
 * Zašto Dugme ne mora da zna kako se proverava ime?
 */
public class Client {
    public static void main(String[] args) {
        Dijalog dijalog = new Dijalog();
        dijalog.polje.upisi("   ");
        dijalog.dugme.klik();
        dijalog.polje.upisi(" Ana ");
        dijalog.dugme.klik();
    }
}

interface Posrednik {
    void potvrdi();
}

class Dijalog implements Posrednik {
    Polje polje = new Polje(this);
    Poruka poruka = new Poruka(this);
    Dugme dugme = new Dugme(this);

    @Override
    public void potvrdi() {
        String ime = ...;
        if (...) {
            poruka.prikazi("Unesi ime.");
        } else {
            ...
        }
    }
}

abstract class Komponenta {
    Posrednik posrednik;

    Komponenta(Posrednik posrednik) {
        this.posrednik = posrednik;
    }
}

class Polje extends Komponenta {
    private String tekst = "";

    Polje(Posrednik posrednik) {
        super(posrednik);
    }

    void upisi(String tekst) {
        this.tekst = tekst;
    }

    String procitaj() {
        return tekst;
    }
}

class Poruka extends Komponenta {
    Poruka(Posrednik posrednik) {
        super(posrednik);
    }

    void prikazi(String tekst) {
        System.out.println(tekst);
    }
}

class Dugme extends Komponenta {
    Dugme(Posrednik posrednik) {
        ...
    }

    void klik() {
        ...
    }
}
