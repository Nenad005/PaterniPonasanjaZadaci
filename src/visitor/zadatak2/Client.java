package visitor.zadatak2;

/*
 * VIS-2 — Dve operacije nad istom strukturom publikacija
 *
 * Knjižara čuva knjige i časopise preko zajedničkog interfejsa.
 * Jedan posetilac sabira cene, drugi broji knjige i časopise odvojeno.
 * Oba posetioca obilaze iste objekte. Ne premeštaj operacije
 * sabiranja ili brojanja u klase Knjiga, Casopis ili Knjizara.
 * Ne koristi instanceof ili kastovanje. Cene su celi brojevi.
 * Svaki posetilac se u zadatom main programu koristi za jedan obilazak.
 *
 * Očekivani ispis:
 * Ukupna cena: 1500
 * Knjige: 2
 * Casopisi: 1
 *
 * Menjaj samo mesta ...; program se do dopune ne kompajlira.
 * Da li za treću operaciju moraš da menjaš klase publikacija?
 * Šta bi morao da menjaš ako uvedeš novi tip publikacije?
 */
public class Client {
    public static void main(String[] args) {
        Knjizara knjizara = new Knjizara();
        SabiranjeCena cene = new SabiranjeCena();
        BrojanjePublikacija brojanje = new BrojanjePublikacija();
        knjizara.obidji(cene);
        knjizara.obidji(brojanje);
        System.out.println("Ukupna cena: " + cene.ukupno);
        System.out.println("Knjige: " + brojanje.knjige);
        System.out.println("Casopisi: " + brojanje.casopisi);
    }
}

interface Publikacija {
    void prihvati(Posetilac posetilac);
}

interface Posetilac {
    void poseti(Knjiga knjiga);
    void poseti(Casopis casopis);
}

class Knjiga implements Publikacija {
    final int cena;

    Knjiga(int cena) {
        this.cena = cena;
    }

    @Override
    public void prihvati(Posetilac posetilac) {
        posetilac.poseti(this);
    }
}

class Casopis implements Publikacija {
    final int cena;

    Casopis(int cena) {
        this.cena = cena;
    }

    @Override
    public void prihvati(Posetilac posetilac) {
        posetilac.poseti(this);
    }
}

class SabiranjeCena implements Posetilac {
    int ukupno;

    @Override
    public void poseti(Knjiga knjiga) {
        ukupno += knjiga.cena;
    }

    @Override
    public void poseti(Casopis casopis) {
        ukupno += casopis.cena;
    }
}

class BrojanjePublikacija implements Posetilac {
    int knjige;
    int casopisi;

    @Override
    public void poseti(Knjiga knjiga) {
        knjige++;
    }

    @Override
    public void poseti(Casopis casopis) {
        casopisi++;
    }
}

class Knjizara {
    Publikacija[] publikacije = {
        new Knjiga(1000), new Casopis(200), new Knjiga(300)
    };

    void obidji(Posetilac posetilac) {
        for (Publikacija publikacija : publikacije) {
            publikacija.prihvati(posetilac);
        }
    }
}
