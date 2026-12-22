# PaterniVezbanje

Za praćenje napretka i svoje beleške koristi [**Progres i beleške**](Paterni%20ponasanja%20-%20Progres%20i%20beleske.md) — checklistu za svih 11 paterna.

Jedan NetBeans projekat: **22 rešene ranije vežbe + 9 rešenih profesorovih zadataka iz PDF-a**.

Profesorovi zadaci su uz odgovarajuće paterne: npr. `cor.zcor1`, `command.zcomm1` i `observer.zobs1`. Umesto `zadatak3`, paket nosi profesorovu oznaku `zxxx1`.
Pogledaj [spisak i napomene o izvorniku](PROFESOROVI_ZADACI.md), posebno tehničke ispravke Observer-a i pretpostavku za treći scenario Template Method zadatka.

## Grane

- **`zadaci`** — podrazumevana grana, zadaci sa prazninama `...`, bez rešenja.
- **`resenja`** — ova grana, svi zadaci su dopunjeni i mogu da se pokrenu.

Zahtevi i pitanja u komentarima ostavljeni su kao originalni tekst zadataka.

## Kako da vežbaš

1. U panelu **Projects → PaterniVezbanje → Source Packages** otvori paket i njegov `Client.java` ili profesorov `ZXXX1.java`.
2. Pročitaj zahtev i očekivani ispis u komentaru na vrhu.
3. Uporedi rešenje sa zadatkom na grani `zadaci` i isprati tok poziva.
4. Desni klik na fajl → **Run File**.
5. Uporedi ispis sa zadatim i objasni tok poziva.

| Redosled | Paket | Zadatak |
|---|---|---|
| 1 | `cor.zadatak1` | Redosled obrade zahteva |
| 2 | `cor.zadatak2` | Samo jedan obrađivač odobrava iznos |
| 3 | `command.zadatak1` | Komanda i primalac |
| 4 | `command.zadatak2` | Zamena komande tokom rada |
| 5 | `interpreter.zadatak1` | Provera sekvence |
| 6 | `interpreter.zadatak2` | Izbor između dve sekvence |
| 7 | `iterator.zadatak1` | Obilazak elemenata kolekcije |
| 8 | `iterator.zadatak2` | Obrnuti obilazak i nezavisni iteratori |
| 9 | `observer.zadatak1` | Obaveštavanje prijavljenih posmatrača |
| 10 | `observer.zadatak2` | Čitanje stanja i odjavljivanje posmatrača |
| 11 | `strategy.zadatak1` | Zamena načina obračuna dostave |
| 12 | `strategy.zadatak2` | Izbor strategije prema budžetu |
| 13 | `state.zadatak1` | Obrada ponude zavisi od njenog stanja |
| 14 | `state.zadatak2` | Pokretanje i pauziranje plejera |
| 15 | `templatemethod.zadatak1` | Zajednički redosled koraka razvoja |
| 16 | `templatemethod.zadatak2` | Šablon sa opcionim korakom (hook) |
| 17 | `mediator.zadatak1` | Koordinacija pripreme ponude |
| 18 | `mediator.zadatak2` | Posrednik između komponenti forme |
| 19 | `memento.zadatak1` | Čuvanje i vraćanje prethodne ponude |
| 20 | `memento.zadatak2` | Više koraka vraćanja teksta |
| 21 | `visitor.zadatak1` | Posetilac određuje odgovorne članove tima |
| 22 | `visitor.zadatak2` | Dve operacije nad istom strukturom publikacija |

## Važno

- Rešenja dopunjavaju mesta **`...`**; izuzeci i pretpostavke za profesorove zadatke dokumentovani su u [napomenama](PROFESOROVI_ZADACI.md).
- **Run File** kompajlira i pokreće samo izabrani fajl.
- **Build Project** sada može da kompajlira svih 31 rešenje.
- **Run Project** podrazumevano pokreće COR-1. Za ostale zadatke koristi **Run File**.
- Bez GUI-ja, baze i dodatnih biblioteka. Potreban je JDK 17 ili noviji.
- Izvorna Markdown verzija zadataka ostaje nepromenjena u roditeljskom folderu.

Komandna linija (ako imaš Ant):

```sh
ant -Djavac.includes=command/zadatak1/Client.java -Drun.class=command.zadatak1.Client run-single
```
