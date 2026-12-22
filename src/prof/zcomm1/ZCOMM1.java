package prof.zcomm1;

/*
 * prof-ZCOMM1 — Command
 * Profesorov zadatak iz dostavljenog PDF-a, strana 2.
 * Dodati kod na mestima ... kako bi se dobila poruka:
 * Danas je lep dan.
 */
public class ZCOMM1 {
    Receiver rec;
    Command cm;

    ZCOMM1() {
        rec = new Receiver();
        cm = new ConcreteCommand(rec);
    }

    Command getCommand() {
        return cm;
    }

    public static void main(String[] args) {
        ZCOMM1 cl = new ZCOMM1();
        Invoker inv = new Invoker(cl.getCommand());
        inv.Execute();
    }
}

class Invoker {
    Command com;

    Invoker(Command com1) {
        com = com1;
    }

    void Execute() {
        com.Execute();
    }
}

interface Command {
    void Execute();
}

class ConcreteCommand implements Command {
    Receiver rec;

    ConcreteCommand(Receiver rec1) {
        rec = rec1;
    }

    @Override
    public void Execute() {
        rec.Action();
    }
}

class Receiver {
    void Action() {
        System.out.println("Danas je lep dan.");
    }
}
