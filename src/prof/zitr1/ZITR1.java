package prof.zitr1;

/*
 * prof-ZITR1 — Iterator
 * Profesorov zadatak iz dostavljenog PDF-a, strana 3 (oznaka RZITR1).
 * Dodati kod na mestima ... kako bi se dobio ispis:
 * Items:
 * 4
 * 2
 * 1
 * 5
 * 3
 *
 * Napomena: IsEnd() u izvorniku vraća true DOK ima elemenata,
 * iako bi naziv mogao da sugeriše suprotno.
 */
public class ZITR1 {
    Aggregate ag;
    Iterator it;

    ZITR1() {
        ag = new ConcreteAggregate();
        it = ag.createIterator();
    }

    public static void main(String[] args) {
        ZITR1 cl = new ZITR1();
        cl.printItems();
    }

    void printItems() {
        System.out.println("Items:");
        it.First();
        while (it.IsEnd()) {
            System.out.println(it.currentItem());
            it.Next();
        }
    }
}

abstract class Aggregate {
    int[] n;

    abstract Iterator createIterator();

    int getItem(int indeks) {
        return n[indeks];
    }

    int getItemsNumber() {
        return n.length;
    }
}

class ConcreteAggregate extends Aggregate {
    ConcreteAggregate() {
        n = new int[]{4, 2, 1, 5, 3};
    }

    @Override
    Iterator createIterator() {
        return new ConcreteIterator(this);
    }
}

abstract class Iterator {
    abstract void First();
    abstract void Next();
    abstract boolean IsEnd();
    abstract int currentItem();
}

class ConcreteIterator extends Iterator {
    ConcreteAggregate ag;
    int indeks;

    ConcreteIterator(ConcreteAggregate ag1) {
        ag = ag1;
    }

    @Override
    void First() {
        indeks = 0;
    }

    @Override
    void Next() {
        indeks++;
    }

    @Override
    boolean IsEnd() {
        return indeks < ag.getItemsNumber();
    }

    @Override
    int currentItem() {
        return ag.getItem(indeks);
    }
}
