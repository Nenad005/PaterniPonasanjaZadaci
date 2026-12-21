package cor.zadatak2;

/*
 * COR-2 — Zahtev obrađuje samo jedan objekat
 *
 * Lanac: referent -> rukovodilac -> odbijanje.
 * Referent odobrava do 1000, rukovodilac do 5000 (uključujući granice).
 * Samo ako ne može da odobri, obrađivač prosleđuje zahtev.
 * Svi iznosi su pozitivni celi brojevi.
 *
 * Očekivani ispis:
 * Referent odobrava 800
 * Referent odobrava 1000
 * Rukovodilac odobrava 3000
 * Rukovodilac odobrava 5000
 * Niko ne odobrava 7000
 *
 * Menjaj samo mesta ...; program se do dopune ne kompajlira.
 * Zašto zahtev za 800 ne treba da stigne do rukovodioca?
 * Po čemu se obrada razlikuje od COR-1?
 */
public class Client {
    public static void main(String[] args) {
        Handler kraj = new Odbijanje();
        Handler rukovodilac = new Odobravalac("Rukovodilac", 5000, kraj);
        Handler referent = new Odobravalac("Referent", 1000, rukovodilac);

        for (int iznos : new int[]{800, 1000, 3000, 5000, 7000}) {
            referent.obradi(iznos);
        }
    }
}

abstract class Handler {
    Handler sledeci;

    Handler(Handler sledeci) {
        this.sledeci = sledeci;
    }

    abstract void obradi(int iznos);
}

class Odobravalac extends Handler {
    String naziv;
    int limit;

    Odobravalac(String naziv, int limit, Handler sledeci) {
        super(sledeci);
        this.naziv = naziv;
        this.limit = limit;
    }

    @Override
    void obradi(int iznos) {
        if (iznos <= limit) {
            System.out.println(naziv + " odobrava " + iznos);
        } else if (sledeci != null) {
            sledeci.obradi(iznos);
        }
    }
}

class Odbijanje extends Handler {
    Odbijanje() {
        super(null);
    }

    @Override
    void obradi(int iznos) {
        System.out.println("Niko ne odobrava " + iznos);
    }
}
