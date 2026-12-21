package iterator.zadatak2;

/*
 * ITR-2 — Obrnuti obilazak i nezavisni iteratori
 *
 * Svaki iterator obilazi nazive od poslednjeg do prvog.
 * Dva iteratora nad istom kolekcijom imaju nezavisne pozicije.
 * Ne menjaj redosled elemenata u nizu i ne dodaj ispise u main.
 *
 * Očekivani ispis:
 * Prvi: Proxy
 * Prvi: Composite
 * Drugi: Proxy
 * Drugi: Composite
 * Drugi: Adapter
 * Prvi: Adapter
 *
 * Menjaj samo mesta ...; program se do dopune ne kompajlira.
 * tekuci() se poziva samo na važećoj poziciji.
 *
 * Zašto pomeranje prvog iteratora ne pomera drugi?
 * Šta bi se dogodilo kada bi indeks bio static?
 */
public class Client {
    public static void main(String[] args) {
        Nazivi nazivi = new Nazivi();
        Iterator prvi = nazivi.napraviIterator();
        Iterator drugi = nazivi.napraviIterator();
        prvi.prvi();
        drugi.prvi();

        System.out.println("Prvi: " + prvi.tekuci());
        prvi.sledeci();
        System.out.println("Prvi: " + prvi.tekuci());
        while (drugi.imaJos()) {
            System.out.println("Drugi: " + drugi.tekuci());
            drugi.sledeci();
        }
        prvi.sledeci();
        System.out.println("Prvi: " + prvi.tekuci());
    }
}

class Nazivi {
    private final String[] elementi = {"Adapter", "Composite", "Proxy"};

    Iterator napraviIterator() {
        return new ObrnutiIterator(this);
    }

    int brojElemenata() {
        return elementi.length;
    }

    String element(int indeks) {
        return elementi[indeks];
    }
}

interface Iterator {
    void prvi();
    void sledeci();
    boolean imaJos();
    String tekuci();
}

class ObrnutiIterator implements Iterator {
    Nazivi kolekcija;
    int indeks;

    ObrnutiIterator(Nazivi kolekcija) {
        this.kolekcija = kolekcija;
    }

    @Override
    public void prvi() {
        indeks = kolekcija.brojElemenata() - 1;
    }

    @Override
    public void sledeci() {
        indeks--;
    }

    @Override
    public boolean imaJos() {
        return indeks >= 0;
    }

    @Override
    public String tekuci() {
        return kolekcija.element(indeks);
    }
}
