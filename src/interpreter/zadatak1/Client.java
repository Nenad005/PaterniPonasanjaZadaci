package interpreter.zadatak1;

/*
 * INT-1 — Provera sekvence
 *
 * Gramatika:
 * Poruka = "Tim", " ", Jezik
 * Jezik = "Java" | "VB"
 *
 * Tačno jedan običan razmak; velika/mala slova se razlikuju.
 * Nema dodatnih reči ni vodećih/završnih razmaka. Kontekst nije null.
 * Literal proverava tačno poklapanje; Jezik proverava izbor;
 * Sekvenca delegira proveru delova svojim podizrazima.
 *
 * Očekivani ispis:
 * "Tim Java" -> true
 * "Tim VB" -> true
 * "Tim Python" -> false
 * "Tim Java danas" -> false
 * "Tim  Java" -> false
 *
 * Menjaj samo mesta ...; program se do dopune ne kompajlira.
 * Koji su izrazi terminalni, koji neterminalni, a šta je kontekst?
 * Zašto pre pristupa nizu treba proveriti broj delova?
 */
public class Client {
    public static void main(String[] args) {
        Izraz pravilo = new Sekvenca(..., ...);
        String[] poruke = {
            "Tim Java", "Tim VB", "Tim Python",
            "Tim Java danas", "Tim  Java"
        };
        for (String poruka : poruke) {
            System.out.println("\"" + poruka + "\" -> "
                    + pravilo.interpretiraj(poruka));
        }
    }
}

interface Izraz {
    boolean interpretiraj(String kontekst);
}

class Literal implements Izraz {
    String tekst;

    Literal(String tekst) {
        this.tekst = tekst;
    }

    @Override
    public boolean interpretiraj(String kontekst) {
        return ...;
    }
}

class Jezik implements Izraz {
    @Override
    public boolean interpretiraj(String kontekst) {
        return ...;
    }
}

class Sekvenca implements Izraz {
    Izraz prvi;
    Izraz drugi;

    Sekvenca(Izraz prvi, Izraz drugi) {
        this.prvi = prvi;
        this.drugi = drugi;
    }

    @Override
    public boolean interpretiraj(String kontekst) {
        String[] delovi = kontekst.split(" ", -1);
        if (...) {
            return false;
        }
        return ...;
    }
}
