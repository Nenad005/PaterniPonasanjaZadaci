package mediator.zadatak1;

/*
 * MED-1 — Koordinacija pripreme ponude
 *
 * Koordinator traži delove ponude za GUI, aplikacionu logiku i bazu
 * isključivo preko posrednika Sef. Konkretni šef bira odgovarajući tim.
 * Timovi nemaju međusobne reference. Ne dodaj kreiranje timova
 * ili provere tipa u Koordinator.
 *
 * Očekivani ispis:
 * GUI ponuda | Ponuda aplikacione logike | Ponuda baze podataka
 *
 * Menjaj samo mesta ...; program se do dopune ne kompajlira.
 * Ko je Mediator, ko ConcreteMediator, a ko Colleague?
 * Gde menjaš izbor tima za bazu bez menjanja Koordinator klase?
 */
public class Client {
    public static void main(String[] args) {
        Sef sef = new SefLaboratorije();
        Koordinator koordinator = new Koordinator(...);
        System.out.println(koordinator.pripremiCelinu());
    }
}

interface Sef {
    String pripremiGUI();
    String pripremiLogiku();
    String pripremiBazu();
}

class SefLaboratorije implements Sef {
    ClanTima gui = new TimGUI(this);
    ClanTima logika = new TimLogika(this);
    ClanTima baza = new TimBaza(this);

    @Override
    public String pripremiGUI() {
        return ...;
    }

    @Override
    public String pripremiLogiku() {
        return ...;
    }

    @Override
    public String pripremiBazu() {
        return ...;
    }
}

abstract class ClanTima {
    Sef sef;

    ClanTima(Sef sef) {
        this.sef = sef;
    }

    abstract String pripremiDeo();
}

class Koordinator extends ClanTima {
    Koordinator(Sef sef) {
        ...
    }

    String pripremiCelinu() {
        return ...;
    }

    @Override
    String pripremiDeo() {
        return "Koordinacija";
    }
}

class TimGUI extends ClanTima {
    TimGUI(Sef sef) {
        super(sef);
    }

    @Override
    String pripremiDeo() {
        return "GUI ponuda";
    }
}

class TimLogika extends ClanTima {
    TimLogika(Sef sef) {
        super(sef);
    }

    @Override
    String pripremiDeo() {
        return "Ponuda aplikacione logike";
    }
}

class TimBaza extends ClanTima {
    TimBaza(Sef sef) {
        super(sef);
    }

    @Override
    String pripremiDeo() {
        return "Ponuda baze podataka";
    }
}
