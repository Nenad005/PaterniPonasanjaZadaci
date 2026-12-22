package prof.zobs1;

import java.util.ArrayList;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

/*
 * prof-ZOBS1 — Observer
 * Profesorov zadatak iz PDF-a, strane 4–6, proveren prema lokalnom ZOBS1.java.
 *
 * Na svake 2 sekunde stanica meri slučajnu temperaturu od -50 do 50.
 * Stanica obaveštava dispečera, a on tri monitora da prikažu temperaturu.
 * Stanica i monitori su konkurentne niti. Posle približno 20 sekundi
 * treba ugasiti stanicu i monitore.
 * Koristeći Observer dopuniti kod na mestima ...
 *
 * Ispis nije determinističan: Monitor:<broj> Temperatura:<temperatura>
 * i poruke Izlaz!!! pri završetku monitora.
 *
 * @author Fon (izvorni zadatak)
 */
public class ZOBS1 {
    public static void main(String[] args) throws InterruptedException {
        MeteoroloskaStanica ms = new MeteoroloskaStanica();
        Thread.sleep(20000);
        ...
        ms.t.join();
    }
}

class Dispecer { // Subject
    ArrayList<ApstraktniMonitor> mon = new ArrayList<>();

    Dispecer() {
        mon.add(...);
        mon.add(...);
        mon.add(...);
    }

    void obavesti() {
        for (ApstraktniMonitor mon1 : mon) {
            ...
        }
    }

    void ugasiStanicu() {
        ...
    }

    int vratiTemperaturu() {
        return 0;
    }
}

class MeteoroloskaStanica extends Dispecer implements Runnable { // ConcreteSubject
    int temperatura;
    boolean signal = true;
    Thread t;

    MeteoroloskaStanica() {
        t = new Thread(this);
        t.start();
    }

    void ugasiNit() {
        signal = false;
    }

    @Override
    public void run() {
        Random random = new Random();
        int max = 101;
        int min = -50;
        while (signal) {
            temperatura = random.nextInt(max) + min;
            ...
            try {
                t.sleep(2000);
            } catch (InterruptedException ex) {
                Logger.getLogger(MeteoroloskaStanica.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        ...
    }

    @Override
    int vratiTemperaturu() {
        return temperatura;
    }
}

abstract class ApstraktniMonitor extends Thread { // Observer
    public abstract void obavesti();
    public abstract void ugasiStanicu();
}

class Monitor extends ApstraktniMonitor { // ConcreteObserver
    MeteoroloskaStanica ms;
    boolean signal = true;
    boolean signal1 = false;
    int brojMonitora;

    Monitor(MeteoroloskaStanica ms, int brojMonitora) {
        this.ms = ms;
        this.brojMonitora = brojMonitora;
        start();
    }

    @Override
    public void run() {
        while (signal) {
            try {
                sleep(10);
                if (signal1) {
                    System.out.println("Monitor:" + brojMonitora + " Temperatura:" + ms.vratiTemperaturu());
                    ...
                }
            } catch (InterruptedException ex) {
                Logger.getLogger(Monitor.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        System.out.println("Izlaz!!!");
    }

    @Override
    public void obavesti() {
        ...
    }

    @Override
    public void ugasiStanicu() {
        ...
    }
}
