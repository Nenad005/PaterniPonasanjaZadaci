package strategy.zadatak1;

/*
 * STR-1 — Zamena načina obračuna dostave
 *
 * Standardna dostava košta 200 + 50 * broj kilograma.
 * Brza dostava košta 400 + 100 * broj kilograma.
 * Isti objekat Porudzbina prvo koristi standardnu pa brzu dostavu.
 * Porudzbina delegira obračun strategiji, bez if/switch izbora tipa.
 * Težina je pozitivan ceo broj; sve cene su celi brojevi.
 *
 * Očekivani ispis:
 * Standardna: 350
 * Brza: 700
 *
 * Menjaj samo mesta ...; program se do dopune ne kompajlira.
 * Ko je Context, ko Strategy, a ko ConcreteStrategy?
 * Kako bi dodao lično preuzimanje bez promene klase Porudzbina?
 */
public class Client {
    public static void main(String[] args) {
        Porudzbina porudzbina = new Porudzbina(new StandardnaDostava());
        System.out.println("Standardna: " + porudzbina.cenaDostave(3));
        porudzbina.postaviDostavu(new BrzaDostava());
        System.out.println("Brza: " + porudzbina.cenaDostave(3));
    }
}

interface Dostava {
    int izracunaj(int kilogrami);
}

class StandardnaDostava implements Dostava {
    @Override
    public int izracunaj(int kilogrami) {
        return 200 + 50 * kilogrami;
    }
}

class BrzaDostava implements Dostava {
    @Override
    public int izracunaj(int kilogrami) {
        return 400 + 100 * kilogrami;
    }
}

class Porudzbina {
    Dostava dostava;

    Porudzbina(Dostava dostava) {
        this.dostava = dostava;
    }

    void postaviDostavu(Dostava dostava) {
        this.dostava = dostava;
    }

    int cenaDostave(int kilogrami) {
        return dostava.izracunaj(kilogrami);
    }
}
