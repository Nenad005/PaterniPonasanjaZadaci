package state.zadatak2;

/*
 * STA-2 — Pokretanje i pauziranje plejera
 *
 * Plejer je u početku pauziran. Pusti ga pokreće, a pauziraj ga pauzira.
 * Ponavljanje operacije koja već odgovara stanju ne menja stanje.
 * Prelaze određuju klase stanja; Plejer samo delegira operacije.
 * Ne dodaj boolean polja, provere tipa ili if/switch u Plejer.
 *
 * Očekivani ispis:
 * Plejer je vec pauziran.
 * Reprodukcija je pokrenuta.
 * Reprodukcija vec traje.
 * Reprodukcija je pauzirana.
 * Plejer je vec pauziran.
 * Reprodukcija je pokrenuta.
 *
 * Menjaj samo mesta ...; program se do dopune ne kompajlira.
 * Zašto isti poziv pusti() može da ima dva različita ponašanja?
 * Ko ovde odlučuje o promeni stanja, a ko bira strategiju u STR-1?
 */
public class Client {
    public static void main(String[] args) {
        Plejer plejer = new Plejer();
        plejer.pauziraj();
        plejer.pusti();
        plejer.pusti();
        plejer.pauziraj();
        plejer.pauziraj();
        plejer.pusti();
    }
}

interface Stanje {
    Stanje pusti();
    Stanje pauziraj();
}

class Pauziran implements Stanje {
    @Override
    public Stanje pusti() {
        System.out.println("Reprodukcija je pokrenuta.");
        return new Reprodukcija();
    }

    @Override
    public Stanje pauziraj() {
        System.out.println("Plejer je vec pauziran.");
        return this;
    }
}

class Reprodukcija implements Stanje {
    @Override
    public Stanje pusti() {
        System.out.println("Reprodukcija vec traje.");
        return this;
    }

    @Override
    public Stanje pauziraj() {
        System.out.println("Reprodukcija je pauzirana.");
        return new Pauziran();
    }
}

class Plejer {
    Stanje stanje = new Pauziran();

    void pusti() {
        stanje = stanje.pusti();
    }

    void pauziraj() {
        stanje = stanje.pauziraj();
    }
}
