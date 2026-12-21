package command.zadatak2;

/*
 * CMD-2 — Zamena komande tokom rada
 *
 * Isti objekat Dugme prvo uključuje pa isključuje ISTU lampu.
 * Promeni operaciju zamenom komande, bez menjanja klase Dugme
 * izvan mesta ... . Konkretne komande pozivaju svog primaoca.
 *
 * Očekivani ispis:
 * Lampa je ukljucena.
 * Lampa je iskljucena.
 *
 * Menjaj samo mesta ...; program se do dopune ne kompajlira.
 * Zašto Dugme ne mora da zna za Lampu ili da ima if za izbor operacije?
 */
public class Client {
    public static void main(String[] args) {
        Lampa lampa = new Lampa();
        Command ukljuci = new UkljuciLampu(lampa);
        Command iskljuci = new IskljuciLampu(lampa);

        Dugme dugme = new Dugme(ukljuci);
        dugme.pritisni();
        dugme.postaviKomandu(iskljuci);
        dugme.pritisni();
    }
}

interface Command {
    void izvrsi();
}

class Dugme {
    Command command;

    Dugme(Command command) {
        this.command = command;
    }

    void postaviKomandu(Command command) {
        this.command = command;
    }

    void pritisni() {
        command.izvrsi();
    }
}

class UkljuciLampu implements Command {
    Lampa lampa;

    UkljuciLampu(Lampa lampa) {
        this.lampa = lampa;
    }

    @Override
    public void izvrsi() {
        lampa.ukljuci();
    }
}

class IskljuciLampu implements Command {
    Lampa lampa;

    IskljuciLampu(Lampa lampa) {
        this.lampa = lampa;
    }

    @Override
    public void izvrsi() {
        lampa.iskljuci();
    }
}

class Lampa {
    void ukljuci() {
        System.out.println("Lampa je ukljucena.");
    }

    void iskljuci() {
        System.out.println("Lampa je iskljucena.");
    }
}
