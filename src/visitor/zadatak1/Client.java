package visitor.zadatak1;

/*
 * VIS-1 — Posetilac određuje odgovorne članove tima
 *
 * Struktura ponude sadrži Strategiju i Metodu.
 * Java i VB posetioci određuju različite odgovorne članove.
 * Struktura obilazi elemente, a svaki element kroz prihvati()
 * poziva odgovarajuću operaciju posetioca i prosleđuje sebe.
 * Ne koristi instanceof, provere tipova ili kastovanje.
 *
 * Očekivani ispis:
 * Java tim:
 * Strategija: Ana
 * Metoda: Marko
 * VB tim:
 * Strategija: Ivana
 * Metoda: Petar
 *
 * Menjaj samo mesta ...; program se do dopune ne kompajlira.
 * Ko su Element, ConcreteElement, Visitor i ObjectStructure?
 * Zašto se odgovarajuća poseti metoda poziva iz konkretne klase elementa?
 */
public class Client {
    public static void main(String[] args) {
        Ponuda ponuda = new Ponuda();
        System.out.println("Java tim:");
        ponuda.odrediOdgovorne(new JavaTim());
        System.out.println("VB tim:");
        ponuda.odrediOdgovorne(new VBTim());
    }
}

interface Posetilac {
    void poseti(Strategija strategija);
    void poseti(Metoda metoda);
}

abstract class Element {
    String odgovoran;
    abstract void prihvati(Posetilac posetilac);
    abstract String opis();
}

class Strategija extends Element {
    @Override
    void prihvati(Posetilac posetilac) {
        posetilac.poseti(this);
    }

    @Override
    String opis() {
        return "Strategija: " + odgovoran;
    }
}

class Metoda extends Element {
    @Override
    void prihvati(Posetilac posetilac) {
        posetilac.poseti(this);
    }

    @Override
    String opis() {
        return "Metoda: " + odgovoran;
    }
}

class JavaTim implements Posetilac {
    @Override
    public void poseti(Strategija strategija) {
        strategija.odgovoran = "Ana";
    }

    @Override
    public void poseti(Metoda metoda) {
        metoda.odgovoran = "Marko";
    }
}

class VBTim implements Posetilac {
    @Override
    public void poseti(Strategija strategija) {
        strategija.odgovoran = "Ivana";
    }

    @Override
    public void poseti(Metoda metoda) {
        metoda.odgovoran = "Petar";
    }
}

class Ponuda {
    Element[] elementi = {new Strategija(), new Metoda()};

    void odrediOdgovorne(Posetilac posetilac) {
        for (Element element : elementi) {
            element.prihvati(posetilac);
            System.out.println(element.opis());
        }
    }
}
