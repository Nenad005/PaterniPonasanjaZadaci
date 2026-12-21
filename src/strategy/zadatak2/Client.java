package strategy.zadatak2;

/*
 * STR-2 — Izbor strategije prema budžetu
 *
 * Java tim bira strategiju razvoja prema budžetu:
 * 0 do 500 uključivo: samo softverski sistem;
 * preko 500 do 1000 uključivo: sistem i programska dokumentacija;
 * preko 1000: sistem i kompletna projektna dokumentacija.
 * Budžet je nenegativan ceo broj.
 *
 * Izbor strategije je u postaviBudzet(). Metoda prikaziPlan()
 * samo delegira strategiji i ne proverava budžet ili tip strategije.
 *
 * Očekivani ispis:
 * Budzet: 500
 * Napraviti softverski sistem.
 * Budzet: 750
 * Napraviti softverski sistem i programsku dokumentaciju.
 * Budzet: 1000
 * Napraviti softverski sistem i programsku dokumentaciju.
 * Budzet: 1500
 * Napraviti softverski sistem i kompletnu projektnu dokumentaciju.
 *
 * Menjaj samo mesta ...; program se do dopune ne kompajlira.
 * Zašto je izbor dozvoljen u postaviBudzet(), ali ga ne ponavljamo
 * u prikaziPlan()? Koja strategija važi baš za 500 i baš za 1000?
 */
public class Client {
    public static void main(String[] args) {
        JavaTim tim = new JavaTim();
        for (int budzet : new int[]{500, 750, 1000, 1500}) {
            System.out.println("Budzet: " + budzet);
            tim.postaviBudzet(budzet);
            tim.prikaziPlan();
        }
    }
}

interface Strategija {
    void prikazi();
}

class OsnovnaStrategija implements Strategija {
    @Override
    public void prikazi() {
        System.out.println("Napraviti softverski sistem.");
    }
}

class ProgramskaDokumentacija implements Strategija {
    @Override
    public void prikazi() {
        System.out.println("Napraviti softverski sistem i programsku dokumentaciju.");
    }
}

class ProjektnaDokumentacija implements Strategija {
    @Override
    public void prikazi() {
        System.out.println("Napraviti softverski sistem i kompletnu projektnu dokumentaciju.");
    }
}

class JavaTim {
    Strategija strategija;

    void postaviBudzet(int budzet) {
        if (budzet <= 500) {
            strategija = new OsnovnaStrategija();
        } else if (budzet <= 1000) {
            strategija = new ProgramskaDokumentacija();
        } else {
            strategija = new ProjektnaDokumentacija();
        }
    }

    void prikaziPlan() {
        strategija.prikazi();
    }
}
