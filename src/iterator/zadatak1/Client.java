package iterator.zadatak1;

/*
 * ITR-1 — Obilazak elemenata kolekcije
 *
 * Dopuni program da klijent obilazi kolekciju isključivo preko iteratora,
 * bez neposrednog pristupa nizu i indeksima iz main metode.
 *
 * Očekivani ispis:
 * Stavke:
 * 4
 * 2
 * 1
 * 5
 * 3
 *
 * Menjaj samo mesta ...; program se do dopune ne kompajlira.
 * imaJos() vraća true dok postoji tekući element.
 * tekuci() se poziva samo kada imaJos() vrati true.
 *
 * Ko čuva elemente, a ko čuva poziciju obilaska?
 * Označi Aggregate, ConcreteAggregate, Iterator i ConcreteIterator.
 */
public class Client {
    public static void main(String[] args) {
        Kolekcija kolekcija = new Brojevi();
        Iterator iterator = kolekcija.napraviIterator();
        System.out.println("Stavke:");
        iterator.prvi();
        while (iterator.imaJos()) {
            System.out.println(iterator.tekuci());
            iterator.sledeci();
        }
    }
}

abstract class Kolekcija {
    int[] elementi;

    abstract Iterator napraviIterator();

    int brojElemenata() {
        return elementi.length;
    }

    int element(int indeks) {
        return elementi[indeks];
    }
}

class Brojevi extends Kolekcija {
    Brojevi() {
        elementi = new int[]{4, 2, 1, 5, 3};
    }

    @Override
    Iterator napraviIterator() {
        return new IteratorBrojeva(this);
    }
}

interface Iterator {
    void prvi();
    void sledeci();
    boolean imaJos();
    int tekuci();
}

class IteratorBrojeva implements Iterator {
    Kolekcija kolekcija;
    int indeks;

    IteratorBrojeva(Kolekcija kolekcija) {
        this.kolekcija = kolekcija;
    }

    @Override
    public void prvi() {
        indeks = 0;
    }

    @Override
    public void sledeci() {
        indeks++;
    }

    @Override
    public boolean imaJos() {
        return indeks < kolekcija.brojElemenata();
    }

    @Override
    public int tekuci() {
        return kolekcija.element(indeks);
    }
}
