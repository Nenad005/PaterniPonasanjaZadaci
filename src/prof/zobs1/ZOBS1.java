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
        ms.ugasiNit();
        ms.t.join();
    }
}

class Dispecer { // Subject
    ArrayList<ApstraktniMonitor> mon = new ArrayList<>();

    Dispecer() {
        mon.add(new Monitor((MeteoroloskaStanica) this, 1));
        mon.add(new Monitor((MeteoroloskaStanica) this, 2));
        mon.add(new Monitor((MeteoroloskaStanica) this, 3));
    }

    void obavesti() {
        for (ApstraktniMonitor mon1 : mon) {
            mon1.obavesti();
        }
    }

    void ugasiStanicu() {
        for (ApstraktniMonitor mon1 : mon) {
            mon1.ugasiStanicu();
        }
    }

    int vratiTemperaturu() {
        return 0;
    }
}

class MeteoroloskaStanica extends Dispecer implements Runnable { // ConcreteSubject
    volatile int temperatura;
    volatile boolean signal = true;
    Thread t;

    MeteoroloskaStanica() {
        // Tehnička ispravka izvornika: ne pokreći niti iz konstruktora
        // nadklase, dok stanica još nije inicijalizovana.
        for (ApstraktniMonitor monitor : mon) {
            monitor.start();
        }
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
            obavesti();
            try {
                Thread.sleep(2000);
            } catch (InterruptedException ex) {
                Logger.getLogger(MeteoroloskaStanica.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        ugasiStanicu();
        for (ApstraktniMonitor monitor : mon) {
            try {
                monitor.join();
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
                return;
            }
        }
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
    volatile boolean signal = true;
    volatile boolean signal1 = false;
    int brojMonitora;

    Monitor(MeteoroloskaStanica ms, int brojMonitora) {
        this.ms = ms;
        this.brojMonitora = brojMonitora;
        // Pokreće ih stanica tek po završetku inicijalizacije.
    }

    @Override
    public void run() {
        while (signal) {
            try {
                sleep(10);
                if (signal1) {
                    System.out.println("Monitor:" + brojMonitora + " Temperatura:" + ms.vratiTemperaturu());
                    signal1 = false;
                }
            } catch (InterruptedException ex) {
                Logger.getLogger(Monitor.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        System.out.println("Izlaz!!!");
    }

    @Override
    public void obavesti() {
        signal1 = true;
    }

    @Override
    public void ugasiStanicu() {
        signal = false;
    }
}
