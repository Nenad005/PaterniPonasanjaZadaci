package prof.zst1;

/*
 * prof-ZST1 — State
 * Profesorov zadatak iz PDF-a, strana 10.
 * @author prof. dr Sinisa Vlajic (izvorni zadatak, 05.12.2017)
 *
 * Dokument može biti neobrađen, obrađen ili storniran.
 * Neobrađen se može obraditi ili stornirati.
 * Obrađen se može stornirati, ali se ne može ponovo obraditi.
 * Storniran se ne može obraditi niti ponovo stornirati.
 * Dopuniti mesta ... da se dobije:
 * Ponuda je obradjena!!!
 * Ne moze da se obradi ponuda, jer je vec obradjena!!!
 * Ponuda je stornirana!!!
 * Ne moze da se stornira ponuda, koja je vec stornirana!!!
 * Ne moze da se obradi stornirana ponuda!!!
 */
public class ZST1 {
    public static void main(String[] args) {
        Dokument d = new Dokument();
        d.obradi();
        d.obradi();
        d.storniraj();
        d.storniraj();
        d.obradi();
    }
}

abstract class Stanje {
    abstract Stanje obradi();
    abstract Stanje storniraj();
}

class Obradjen extends Stanje {
    @Override
    Stanje obradi() {
        System.out.println("Ne moze da se obradi ponuda, jer je vec obradjena!!!");
        return this;
    }

    @Override
    Stanje storniraj() {
        System.out.println("Ponuda je stornirana!!!");
        return new Storniran();
    }
}

class Neobradjen extends Stanje {
    @Override
    Stanje obradi() {
        System.out.println("Ponuda je obradjena!!!");
        return new Obradjen();
    }

    @Override
    Stanje storniraj() {
        System.out.println("Ponuda je stornirana!!!");
        return new Storniran();
    }
}

class Storniran extends Stanje {
    @Override
    Stanje obradi() {
        System.out.println("Ne moze da se obradi stornirana ponuda!!!");
        return this;
    }

    @Override
    Stanje storniraj() {
        System.out.println("Ne moze da se stornira ponuda, koja je vec stornirana!!!");
        return this;
    }
}

class Dokument {
    Stanje stanjeDokumenta;

    Dokument() {
        stanjeDokumenta = new Neobradjen();
    }

    void obradi() {
        stanjeDokumenta = stanjeDokumenta.obradi();
    }

    void storniraj() {
        stanjeDokumenta = stanjeDokumenta.storniraj();
    }
}
