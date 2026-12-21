package templatemethod.zadatak2;

/*
 * TM-2 — Šablon sa opcionim korakom (hook)
 *
 * Svaki napitak se priprema redom: zagrej vodu, dodaj osnovu,
 * eventualno dodaj dodatak, posluži.
 * Hook zeliDodatak() podrazumevano vraća true.
 * Kafa koristi podrazumevani hook, a Čaj ga redefiniše da preskoči dodatak.
 * Ne redefiniši pripremi() i ne proveravaj konkretan tip napitka.
 *
 * Očekivani ispis:
 * Kafa:
 * Zagrej vodu.
 * Dodaj kafu.
 * Dodaj mleko.
 * Posluzi napitak.
 * Caj:
 * Zagrej vodu.
 * Dodaj caj.
 * Posluzi napitak.
 *
 * Menjaj samo mesta ...; program se do dopune ne kompajlira.
 * Zašto hook ne mora da bude apstraktan?
 * Ko određuje redosled, a ko odlučuje da li se dodatak dodaje?
 */
public class Client {
    public static void main(String[] args) {
        Napitak kafa = new Kafa();
        Napitak caj = new Caj();
        System.out.println("Kafa:");
        kafa.pripremi();
        System.out.println("Caj:");
        caj.pripremi();
    }
}

abstract class Napitak {
    final void pripremi() {
        zagrejVodu();
        dodajOsnovu();
        if (zeliDodatak()) {
            dodajDodatak();
        }
        posluzi();
    }

    void zagrejVodu() {
        System.out.println("Zagrej vodu.");
    }

    abstract void dodajOsnovu();
    abstract void dodajDodatak();

    boolean zeliDodatak() {
        return true;
    }

    void posluzi() {
        System.out.println("Posluzi napitak.");
    }
}

class Kafa extends Napitak {
    @Override
    void dodajOsnovu() {
        System.out.println("Dodaj kafu.");
    }

    @Override
    void dodajDodatak() {
        System.out.println("Dodaj mleko.");
    }
}

class Caj extends Napitak {
    @Override
    void dodajOsnovu() {
        System.out.println("Dodaj caj.");
    }

    @Override
    void dodajDodatak() {
        System.out.println("Dodaj limun.");
    }

    @Override
    boolean zeliDodatak() {
        return false;
    }
}
