package memento.zadatak2;

import java.util.ArrayDeque;
import java.util.Deque;

/*
 * MEM-2 — Više koraka vraćanja teksta
 *
 * Editor čuva tekst, a Istorija čuva njegove snimke na steku.
 * sacuvaj() pamti trenutno stanje. ponisti() uklanja poslednji
 * sačuvani snimak i vraća editor u to stanje (LIFO).
 * Ako je stek prazan, ispiši zadatu poruku i ne menjaj editor.
 * Istorija ne pristupa sadržaju snimka. Ne dodaj redo funkcionalnost.
 *
 * Očekivani ispis:
 * Tekst: ABC
 * Tekst: AB
 * Tekst: A
 * Nema sacuvanih stanja.
 * Tekst: A
 *
 * Menjaj samo mesta ...; program se do dopune ne kompajlira.
 * Zašto se koristi pop(), a ne peek() pri poništavanju?
 * Zašto je bezbedno da snimak čuva String bez pravljenja njegove kopije?
 */
public class Client {
    public static void main(String[] args) {
        Editor editor = new Editor();
        Istorija istorija = new Istorija(editor);
        editor.postaviTekst("A");
        istorija.sacuvaj();
        editor.postaviTekst("AB");
        istorija.sacuvaj();
        editor.postaviTekst("ABC");
        System.out.println("Tekst: " + editor.vratiTekst());
        istorija.ponisti();
        System.out.println("Tekst: " + editor.vratiTekst());
        istorija.ponisti();
        System.out.println("Tekst: " + editor.vratiTekst());
        istorija.ponisti();
        System.out.println("Tekst: " + editor.vratiTekst());
    }
}

class Editor {
    private String tekst = "";

    void postaviTekst(String tekst) {
        this.tekst = tekst;
    }

    String vratiTekst() {
        return tekst;
    }

    Snimak sacuvaj() {
        return ...;
    }

    void vrati(Snimak snimak) {
        ...
    }

    static final class Snimak {
        private final String tekst;

        private Snimak(String tekst) {
            ...
        }
    }
}

class Istorija {
    Editor editor;
    Deque<Editor.Snimak> snimci = new ArrayDeque<>();

    Istorija(Editor editor) {
        this.editor = editor;
    }

    void sacuvaj() {
        ...
    }

    void ponisti() {
        if (...) {
            System.out.println("Nema sacuvanih stanja.");
            return;
        }
        ...
    }
}
