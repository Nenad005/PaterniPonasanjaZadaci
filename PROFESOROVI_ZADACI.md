# Profesorovi zadaci iz dostavljenog PDF-a

Oznaka **prof-ZXXX1** razlikuje profesorove zadatke od ranijih 22 vežbe.
U Javi su nazivi paketa `prof.zxxx1`, jer crtica nije dozvoljena u identifikatoru.
Svaki fajl ima svoj `main`; koristi **Run File**.

| Oznaka | Patern | Fajl | Strane PDF-a |
|---|---|---|---|
| prof-ZCOR1 | Chain of Responsibility | [ZCOR1.java](src/prof/zcor1/ZCOR1.java) | 1 |
| prof-ZCOMM1 | Command | [ZCOMM1.java](src/prof/zcomm1/ZCOMM1.java) | 2 |
| prof-ZITR1 | Iterator | [ZITR1.java](src/prof/zitr1/ZITR1.java) | 3 |
| prof-ZOBS1 | Observer | [ZOBS1.java](src/prof/zobs1/ZOBS1.java) | 4–6 |
| prof-ZSTR1 | Strategy | [ZSTR1.java](src/prof/zstr1/ZSTR1.java) | 7–9 |
| prof-ZST1 | State | [ZST1.java](src/prof/zst1/ZST1.java) | 10 |
| prof-ZTM1 | Template Method | [ZTM1.java](src/prof/ztm1/ZTM1.java) | 11–12 |
| prof-ZMEM1 | Memento | [ZMEM1.java](src/prof/zmem1/ZMEM1.java) | 13 |
| prof-ZVS1 | Visitor | [ZVS1.java](src/prof/zvs1/ZVS1.java) | 14–16 |

## Izvori i prilagođavanje

- Izvor je korisnikov PDF sa profesorovim zadacima; gde postoje lokalni Java izvornici, korišćeni su i oni. Originalni izvornici nisu menjani.
- Zadržani su zahtevi, tokovi programa i mesta za dopunjavanje. Promenjeni su paketi i nazivi glavnih klasa radi izolacije zadataka i pokretanja u NetBeans-u; formatiranje i komentari prilagođeni su čitljivosti.
- U izvornicima postoje oznake `RZITR1`, `RZSTR1` i `ZPST1`; ovde su ujednačene kao `ZITR1`, `ZSTR1` i `ZST1`.
- Kod Memento-a `main` je izdvojen iz Caretaker-a u javnu klasu `ZMEM1`.
- Profesorov PDF **ne sadrži Interpreter i Mediator**, zato nisu izmišljeni dodatni profesorovi zadaci za njih.
- Observer deo koji PDF označava kao nedostajući proveren je u lokalnom `ZOBS1.java`.
- Za Visitor nije pronađen lokalni zadatak. Nedostajući redovi 90–92 rekonstruisani su kao zatvaranje poslednje metode i klase `PostojecaOgranicenja2`. Rekonstrukcija nije potvrđen doslovni izvor.
- U Visitor zahtevu stoji „vece od 0”, a u metodi „veci od 0”; ostavljen je tekst metode. Završni razmaci nisu bitni.

## ZOBS1 — konkurentno izvršavanje

Izvorni zadatak koristi zastavice tipa `boolean` za komunikaciju između niti, pokreće monitore tokom konstrukcije dispečera i ne garantuje obradu svakog merenja. Na grani `zadaci` to je ostavljeno kao u izvorniku.

Na grani `resenja`, pored dopuna praznina, dodaju se `volatile` kvalifikatori za deljeno stanje i odlaže pokretanje monitora do završetka konstrukcije stanice. Završetak stanice čeka završetak monitora. To su eksplicitne tehničke ispravke radi vidljivosti promena i bezbednijeg životnog ciklusa niti, a ne deo izvornih praznina.

Program radi približno **20 sekundi**. Temperature su slučajne i redosled ispisa monitora nije garantovan. Signalizacija ostaje jednostavna kao u zadatku — nije red poruka niti garancija isporuke svakog merenja.

## ZTM1 — pretpostavka za treći scenario

U scenariju c) nije precizirano da li je cilj 105% troškova sa početka zarade ili troškova koji nastavljaju da rastu tokom rada.

Ako se uslov stalno poredi sa **novim ukupnim troškovima**, svaka zarada `z` daje:

- iznosu `+z/2`, jer se druga polovina potroši;
- ukupnim troškovima `+z/2`;
- razlici `iznos - 1.05 * sumaTrosak` promenu **`-0.025 * z`**.

Dakle, ako cilj nije dostignut na početku, takva petlja ga nikada neće dostići.

**Grana `resenja` zato koristi jasno označenu interpretaciju:** cilj je `1.05 * sumaTrosak` izračunat **na početku poziva `zaradi()`**. Tokom zarade polovina svakog prihoda se odbija od iznosa i dodaje ukupnim troškovima, ali cilj tog poziva ostaje fiksan. To nije jedino moguće tumačenje niti tvrdnja o profesorovom zvaničnom rešenju.

U trećem scenariju ne treba pozivati `trosi(zarada / 2)` iz `zaradi()`, jer izvorni `trosi(double)` ponovo poziva `zaradi()` i stvara rekurziju. Troškovi rada knjiže se neposredno.
