package templatemethod.zadatak1;

/*
 * TM-1 — Zajednički redosled koraka razvoja
 *
 * Metoda koraciRazvoja() zadaje redosled:
 * izbor strategije, izbor metode, izbor modela.
 * Podklase određuju sadržaj pojedinačnih koraka, ne redosled.
 * Vrati jednu rečenicu sastavljanjem rezultata tri operacije.
 *
 * Očekivani ispis:
 * Java: Use case driven; Larman; iterativno-inkrementalni.
 * VB: Test driven; Extreme programming; iterativno-inkrementalni.
 *
 * Menjaj samo mesta ...; program se do dopune ne kompajlira.
 * Koja metoda je Template Method, a koje su primitivne operacije?
 * Zašto je koraciRazvoja() final? Kako se ovo razlikuje od Strategy?
 */
public class Client {
    public static void main(String[] args) {
        Razvoj javaTim = new JavaTim();
        Razvoj vbTim = new VBTim();
        System.out.println("Java: " + javaTim.koraciRazvoja());
        System.out.println("VB: " + vbTim.koraciRazvoja());
    }
}

abstract class Razvoj {
    final String koraciRazvoja() {
        return izborStrategije() + "; " + izborMetode() + "; " + izborModela();
    }

    abstract String izborStrategije();
    abstract String izborMetode();
    abstract String izborModela();
}

class JavaTim extends Razvoj {
    @Override
    String izborStrategije() {
        return "Use case driven";
    }

    @Override
    String izborMetode() {
        return "Larman";
    }

    @Override
    String izborModela() {
        return "iterativno-inkrementalni.";
    }
}

class VBTim extends Razvoj {
    @Override
    String izborStrategije() {
        return "Test driven";
    }

    @Override
    String izborMetode() {
        return "Extreme programming";
    }

    @Override
    String izborModela() {
        return "iterativno-inkrementalni.";
    }
}
