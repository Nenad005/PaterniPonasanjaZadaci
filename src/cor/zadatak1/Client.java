package cor.zadatak1;

/*
 * COR-1 — Redosled obrade zahteva
 *
 * Dopuni mesta označena sa ... tako da jednim pozivom preko objekta c dobiješ:
 * Zahtev je primljen.
 * Zahtev je proveren.
 * Zahtev je evidentiran.
 *
 * Svaki obrađivač doprinosi svojom porukom. Ne menjaj tekst poruka.
 * Menjaj kod samo na mestima ...; program se do dopune ne kompajlira.
 *
 * Za razmišljanje: kojim redosledom se ulazi u obradi(), a kojim
 * redosledom nastaje ispis? Zašto redosledi nisu isti?
 */
public class Client {
    public static void main(String[] args) {
        Handler a = new Prijem(null);
        Handler b = new Provera(a);
        Handler c = new Evidencija(b);
        c.obradi();
    }
}

class Handler {
    Handler sledeci;

    Handler(Handler sledeci) {
        this.sledeci = sledeci;
    }

    void obradi() {
        if (sledeci != null) {
            sledeci.obradi();
        }
    }
}

class Prijem extends Handler {
    Prijem(Handler sledeci) {
        super(sledeci);
    }

    @Override
    void obradi() {
        super.obradi();
        System.out.println("Zahtev je primljen.");
    }
}

class Provera extends Handler {
    Provera(Handler sledeci) {
        super(sledeci);
    }

    @Override
    void obradi() {
        super.obradi();
        System.out.println("Zahtev je proveren.");
    }
}

class Evidencija extends Handler {
    Evidencija(Handler sledeci) {
        super(sledeci);
    }

    @Override
    void obradi() {
        super.obradi();
        System.out.println("Zahtev je evidentiran.");
    }
}
