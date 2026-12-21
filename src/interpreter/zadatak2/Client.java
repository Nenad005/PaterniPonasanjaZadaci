package interpreter.zadatak2;

/*
 * INT-2 — Izbor između dve sekvence
 *
 * Gramatika:
 * Zahtev = Ukljuci | Iskljuci
 * Ukljuci = "Ukljuci", " ", "lampu"
 * Iskljuci = "Iskljuci", " ", "lampu"
 *
 * Tačno jedan običan razmak, razlikuju se velika/mala slova.
 * Nema dodatnih reči ni vodećih/završnih razmaka. Kontekst nije null.
 * Samo proveravaj pripadnost gramatici — ne izvršavaj zahteve.
 * Izbor delegira podizrazima, ne poredi cele dozvoljene rečenice.
 *
 * Očekivani ispis:
 * "Ukljuci lampu" -> true
 * "Iskljuci lampu" -> true
 * "Ukljuci televizor" -> false
 * "Ugasi lampu" -> false
 * "Iskljuci lampu sada" -> false
 *
 * Menjaj samo mesta ...; program se do dopune ne kompajlira.
 * Nacrtaj stablo izraza. Zašto su Sekvenca i Izbor neterminalni?
 * Kako bi samo u main dodao alternativu "Proveri lampu"?
 */
public class Client {
    public static void main(String[] args) {
        Izraz ukljuci = new Sekvenca(
                new Literal("Ukljuci"), new Literal("lampu"));
        Izraz iskljuci = new Sekvenca(
                new Literal("Iskljuci"), new Literal("lampu"));
        Izraz zahtev = new Izbor(ukljuci, iskljuci);

        String[] poruke = {
            "Ukljuci lampu", "Iskljuci lampu",
            "Ukljuci televizor", "Ugasi lampu",
            "Iskljuci lampu sada"
        };
        for (String poruka : poruke) {
            System.out.println("\"" + poruka + "\" -> "
                    + zahtev.interpretiraj(poruka));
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
        return tekst.equals(kontekst);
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
        if (delovi.length != 2) {
            return false;
        }
        return prvi.interpretiraj(delovi[0]) && drugi.interpretiraj(delovi[1]);
    }
}

class Izbor implements Izraz {
    Izraz levi;
    Izraz desni;

    Izbor(Izraz levi, Izraz desni) {
        this.levi = levi;
        this.desni = desni;
    }

    @Override
    public boolean interpretiraj(String kontekst) {
        return levi.interpretiraj(kontekst) || desni.interpretiraj(kontekst);
    }
}
