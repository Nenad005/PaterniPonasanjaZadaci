package prof.zstr1;

import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Stack;
import java.util.TreeSet;
import java.util.Vector;

/*
 * prof-ZSTR1 — Strategy
 * Profesorov zadatak iz PDF-a, strane 7–9 (glavna klasa u izvorniku: RZSTR1).
 * Dopuniti kod na mestima ... kako bi različite kolekcije mogle
 * da sortiraju stringove korišćenjem Strategy paterna.
 *
 * Prve četiri liste sortiraju se rastuće. Skupovi HashSet i
 * LinkedHashSet obrađuju se strategijom koja vraća rastuće uređen skup.
 * TreeSet koristi sopstveni poredak; poslednja strategija vraća
 * TreeSet sa opadajućim poretkom.
 * Rastući ispis: Laza Mika Pera Sima
 * Opadajući ispis: Sima Pera Mika Laza
 * Izvorni ispis HashSet-a nije garantovan.
 */
public class ZSTR1 {
    public static void main(String[] args) {
        Kolekcija kol1 = new Kolekcija(new ArrayList<String>(), new Strategija1());
        kol1.obradiKolekciju();
        Kolekcija kol2 = new Kolekcija(new LinkedList<String>(), new Strategija1());
        kol2.obradiKolekciju();
        Kolekcija kol3 = new Kolekcija(new Vector<String>(), new Strategija1());
        kol3.obradiKolekciju();
        Kolekcija kol4 = new Kolekcija(new Stack<String>(), new Strategija1());
        kol4.obradiKolekciju();
        Kolekcija kol5 = new Kolekcija(new HashSet<String>(), new Strategija2());
        kol5.obradiKolekciju();
        Kolekcija kol6 = new Kolekcija(new LinkedHashSet<String>(), new Strategija2());
        kol6.obradiKolekciju();
        Kolekcija kol7 = new Kolekcija(new TreeSet<String>(), new Strategija());
        kol7.obradiKolekciju();
        Kolekcija kol8 = new Kolekcija(new TreeSet<String>(new MojComparator1()), new Strategija());
        kol8.obradiKolekciju();
        Kolekcija kol9 = new Kolekcija(new TreeSet<String>(), new Strategija3());
        kol9.obradiKolekciju();
    }
}

class Strategija { // Strategy
    AbstractCollection<String> sortirajKolekciju(AbstractCollection<String> ac) {
        return ac;
    }
}

class Strategija1 extends Strategija { // ConcreteStrategy1
    @Override
    AbstractCollection<String> sortirajKolekciju(AbstractCollection<String> ac) {
        MojComparator mc = new MojComparator();
        ((AbstractList<String>) ac).sort(mc);
        return ac;
    }
}

class Strategija2 extends Strategija { // ConcreteStrategy2
    @Override
    AbstractCollection<String> sortirajKolekciju(AbstractCollection<String> ac) {
        ac = new TreeSet<String>(ac);
        return ac;
    }
}

class Strategija3 extends Strategija { // ConcreteStrategy3
    @Override
    AbstractCollection<String> sortirajKolekciju(AbstractCollection<String> ac) {
        MojComparator1 mc = new MojComparator1();
        TreeSet ts = new TreeSet<String>(mc);
        Iterator itr = ac.iterator();
        while (itr.hasNext()) {
            ts.add(itr.next());
        }
        return ts;
    }
}

class Kolekcija { // Context
    AbstractCollection<String> ac;
    Strategija st;

    Kolekcija(AbstractCollection<String> ac, Strategija st) {
        this.ac = ac;
        this.st = st;
    }

    void obradiKolekciju() {
        AbstractCollection<String> ac1;
        System.out.println("Kolekcija: " + ac.getClass().getSimpleName());
        napuniKolekciju();
        prolazakKrozListu();
        ac1 = ac;
        ac = sortirajKolekciju();
        prolazakKrozListu();
        ac = ac1;
    }

    void napuniKolekciju() {
        ac.add("Pera");
        ac.add("Mika");
        ac.add("Laza");
        ac.add("Sima");
    }

    AbstractCollection<String> sortirajKolekciju() {
        return st.sortirajKolekciju(ac);
    }

    void prolazakKrozListu() {
        Iterator itr = ac.iterator();
        System.out.println("Lista imena:");
        while (itr.hasNext()) {
            System.out.print(itr.next() + " ");
        }
        System.out.println("");
    }
}

class MojComparator implements Comparator<String> {
    @Override
    public int compare(String s1, String s2) {
        return s1.compareTo(s2);
    }
}

class MojComparator1 implements Comparator<String> {
    @Override
    public int compare(String s1, String s2) {
        return s2.compareTo(s1);
    }
}
