package prof.zvs1;

import java.util.ArrayList;

/*
 * prof-ZVS1 — Visitor
 * @author prof. dr Sinisa Vlajic (izvorni zadatak)
 * Profesorov zadatak iz PDF-a, strane 14–16.
 * Dopuniti mesta ... kako bi se dobio ispis:
 *
 * 1. ogranicenje: Racun je vezan za nula ili vise stavki racuna kada je u stanju neobradjen.
 * Racun je vezan za 1 ili vise stavki racuna kada je u stanju obradjen.
 * Jedna stavka racuna je vezana za jedan racun.
 * 2. ogranicenje: Racun je vezan za nula ili jednog poslovnog partnera kada je u stanju neobradjen.
 * Racun je vezan za 1 poslovnog partnera kada je u stanju obradjen.
 * Jedan poslovni partner je vezan za 0 ili vise racuna.
 * 3. ogranicenje: ID racuna je ceo broj.
 * ID racuna je primarni kljuc.
 * ID racuna mora biti veci od 0.
 *
 * Napomena: PDF navodi da redovi 90–92 nedostaju. U tim redovima
 * pretpostavljen je kraj poslednje metode i klase PostojecaOgranicenja2.
 * To je rekonstrukcija strukture, ne potvrđen doslovni prepis.
 * U zahtevu piše "vece", a u izvornoj metodi "veci"; zadržana je metoda.
 * Za poređenje ispisa zanemari završne razmake.
 */
public class ZVS1 {
    public static void main(String[] args) {
        PostojecaOgranicenja po = ...;
        Klijent kl = new Klijent(po);
        kl.prikaziOgranicenja();
    }
}

class Klijent {
    PostojecaOgranicenja po;
    ArrayList<Ogranicenje> og = new ArrayList<>();

    Klijent(PostojecaOgranicenja po) {
        this.po = po;
        ...
    }

    void prikaziOgranicenja() {
        int brojac = 1;
        for (Ogranicenje og1 : og) {
            System.out.println((brojac++) + ". ogranicenje: " + og1.vratiOgranicenje(po));
        }
    }
}

interface PostojecaOgranicenja { // Visitor
    String vratiStrukturnoOgranicenje1(StrukturnoOgranicenje1 so1);
    String vratiStrukturnoOgranicenje2(StrukturnoOgranicenje2 so2);
    String vratiVrednosnoOgranicenje1(VrednosnoOgranicenje1 vo1);
}

class PostojecaOgranicenja1 implements PostojecaOgranicenja { // ConcreteVisitor1
    @Override
    public String vratiStrukturnoOgranicenje1(StrukturnoOgranicenje1 so1) {
        return "Racun je vezan za nula ili vise stavki racuna kada je u stanju neobradjen. \n"
                + so1.vratiStrukturnoOgranicenje1();
    }

    @Override
    public String vratiStrukturnoOgranicenje2(StrukturnoOgranicenje2 so2) {
        return "Racun je vezan za nula ili jednog poslovnog partnera kada je u stanju neobradjen. \n"
                + so2.vratiStrukturnoOgranicenje2();
    }

    @Override
    public String vratiVrednosnoOgranicenje1(VrednosnoOgranicenje1 vo1) {
        return "ID racuna je ceo broj. \n" + vo1.vratiVrednosnoOgranicenje1();
    }
}

class PostojecaOgranicenja2 implements PostojecaOgranicenja { // ConcreteVisitor2
    @Override
    public String vratiStrukturnoOgranicenje1(StrukturnoOgranicenje1 so1) {
        ...
    }

    @Override
    public String vratiStrukturnoOgranicenje2(StrukturnoOgranicenje2 so2) {
        ...
    }

    @Override
    public String vratiVrednosnoOgranicenje1(VrednosnoOgranicenje1 vo1) {
        ...
    }
}

interface Ogranicenje { // Element
    String vratiOgranicenje(PostojecaOgranicenja po);
}

class StrukturnoOgranicenje1 implements Ogranicenje { // ConcreteElement1
    @Override
    public String vratiOgranicenje(PostojecaOgranicenja po) {
        return ...;
    }

    String vratiStrukturnoOgranicenje1() {
        return "Racun je vezan za 1 ili vise stavki racuna kada je u stanju obradjen. ";
    }

    String vratiStrukturnoOgranicenje11() {
        return "Jedna stavka racuna je vezana za jedan racun.";
    }
}

class StrukturnoOgranicenje2 implements Ogranicenje { // ConcreteElement2
    @Override
    public String vratiOgranicenje(PostojecaOgranicenja po) {
        return ...;
    }

    String vratiStrukturnoOgranicenje2() {
        return "Racun je vezan za 1 poslovnog partnera kada je u stanju obradjen. ";
    }

    String vratiStrukturnoOgranicenje21() {
        return "Jedan poslovni partner je vezan za 0 ili vise racuna.";
    }
}

class VrednosnoOgranicenje1 implements Ogranicenje { // ConcreteElement3
    @Override
    public String vratiOgranicenje(PostojecaOgranicenja po) {
        return ...;
    }

    String vratiVrednosnoOgranicenje1() {
        return "ID racuna je primarni kljuc.";
    }

    String vratiVrednosnoOgranicenje11() {
        return "ID racuna mora biti veci od 0. ";
    }
}
