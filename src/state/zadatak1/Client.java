package state.zadatak1;

/*
 * STA-1 — Obrada ponude zavisi od njenog stanja
 *
 * Nova ponuda je neobrađena. Prva obrada prelazi u stanje obrađena.
 * Ponovna obrada ne menja stanje. Postavljanje null stanja znači
 * prelazak u posebno stanje koje predstavlja nepostojeću ponudu.
 * Ponuda.obradi() samo delegira i pamti stanje koje dobije nazad;
 * ne koristi if/switch za prepoznavanje konkretnog stanja.
 *
 * Očekivani ispis:
 * Ponuda je obradjena.
 * Ponuda je vec obradjena.
 * Ponuda ne postoji.
 * Ponuda ne postoji.
 *
 * Menjaj samo mesta ...; program se do dopune ne kompajlira.
 * Ko je Context, ko State, a ko ConcreteState?
 * Zašto obradi() mora da zapamti vraćeno stanje?
 */
public class Client {
    public static void main(String[] args) {
        Ponuda ponuda = new Ponuda();
        ponuda.obradi();
        ponuda.obradi();
        ponuda.postaviStanje(null);
        ponuda.obradi();
        ponuda.obradi();
    }
}

interface Stanje {
    Stanje obradi();
}

class Neobradjena implements Stanje {
    @Override
    public Stanje obradi() {
        System.out.println("Ponuda je obradjena.");
        return new Obradjena();
    }
}

class Obradjena implements Stanje {
    @Override
    public Stanje obradi() {
        System.out.println("Ponuda je vec obradjena.");
        return this;
    }
}

class Nepostojeca implements Stanje {
    @Override
    public Stanje obradi() {
        System.out.println("Ponuda ne postoji.");
        return this;
    }
}

class Ponuda {
    Stanje stanje;

    Ponuda() {
        stanje = new Neobradjena();
    }

    void postaviStanje(Stanje stanje) {
        if (stanje != null) {
            this.stanje = stanje;
        } else {
            this.stanje = new Nepostojeca();
        }
    }

    void obradi() {
        stanje = stanje.obradi();
    }
}
