package command.zadatak1;

/*
 * CMD-1 — Povezivanje komande sa primaocem
 *
 * Invoker sme da zna samo za interfejs Command.
 * Stvarno ispisivanje ostaje u Receiver.
 *
 * Očekivani ispis:
 * Ponuda je poslata.
 *
 * Menjaj samo mesta ...; program se do dopune ne kompajlira.
 *
 * Ko povezuje komandu i primaoca, ko traži izvršenje, a ko obavlja posao?
 * Označi Client, Invoker, Command, ConcreteCommand i Receiver.
 */
public class Client {
    Receiver receiver;
    Command command;

    Client() {
        receiver = new Receiver();
        command = new PosaljiPonudu(receiver);
    }

    Command vratiKomandu() {
        return command;
    }

    public static void main(String[] args) {
        Client client = new Client();
        Invoker invoker = new Invoker(client.vratiKomandu());
        invoker.izvrsi();
    }
}

interface Command {
    void izvrsi();
}

class PosaljiPonudu implements Command {
    Receiver receiver;

    PosaljiPonudu(Receiver receiver) {
        this.receiver = receiver;
    }

    @Override
    public void izvrsi() {
        receiver.posalji();
    }
}

class Invoker {
    Command command;

    Invoker(Command command) {
        this.command = command;
    }

    void izvrsi() {
        command.izvrsi();
    }
}

class Receiver {
    void posalji() {
        System.out.println("Ponuda je poslata.");
    }
}
