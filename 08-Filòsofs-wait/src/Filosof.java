import java.util.Random;

public class Filosof extends Thread {
    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana = 0;
    private int comensal;
    private final Random rnd = new Random();

    public Filosof(int comensal) {
        super("Fil" + comensal);
        this.comensal = comensal;
    }

    public Forquilla getForquillaEsquerra() { return forquillaEsquerra; }
    public void setForquillaEsquerra(Forquilla f) { this.forquillaEsquerra = f; }

    public Forquilla getForquillaDreta() { return forquillaDreta; }
    public void setForquillaDreta(Forquilla f) { this.forquillaDreta = f; }

    public int getGana() { return gana; }

    private void espera(int minMs, int maxMs) throws InterruptedException {
        Thread.sleep(minMs + rnd.nextInt(maxMs - minMs + 1));
    }

    public void agafarForquillaEsquerra() throws InterruptedException {
        System.out.println(getName() + " intenta agafar forquilla esquerra");
        synchronized (forquillaEsquerra) {
            while (forquillaEsquerra.getPropietari() != Forquilla.LLIURE) {
                System.out.println(getName() + " espera forquilla esq en mans de:" + forquillaEsquerra.getPropietari());
                forquillaEsquerra.wait();
            }
            forquillaEsquerra.setPropietari(comensal);
        }
    }

    public boolean agafarForquillaDreta() {
        synchronized (forquillaDreta) {
            if (forquillaDreta.getPropietari() == Forquilla.LLIURE) {
                forquillaDreta.setPropietari(comensal);
                return true;
            }
            return false;
        }
    }

    public void agafarForquilles() throws InterruptedException {
        boolean teLesDues = false;
        while (!teLesDues) {
            agafarForquillaEsquerra();
            if (agafarForquillaDreta()) {
                teLesDues = true;
            } else {
                dixar(forquillaEsquerra);
                gana++;
                espera(500, 1000);
            }
        }
        System.out.println(getName() + " té forquilles esq(" + forquillaEsquerra.getNumero() 
        + ") dreta(" + forquillaDreta.getNumero() + ") i gana:" + gana);
    }

    private void dixar(Forquilla f) {
        synchronized (f) {
            f.setPropietari(Forquilla.LLIURE);
            f.notifyAll();
        }
    }

    public void dixarForquilles() {
        dixar(forquillaEsquerra);
        dixar(forquillaDreta);
    }

    public void menjar() throws InterruptedException {
        agafarForquilles();
        System.out.println(getName() + " menja");
        espera(1000, 2000);
        dixarForquilles();
        System.out.println(getName() + " ha acabat de menjar");
        gana = 0;
    }

    public void pensar() throws InterruptedException {
        System.out.println(getName() + " pensant");
        espera(1000, 2000);
    }

    @Override
    public void run() {
        try {
            while (true) {
                menjar();
                pensar();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}