import java.util.Random;

public class Filosof extends Thread {
    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana = 0;
    private final Random rnd = new Random();

    public Filosof(String nom) { super(nom); }

    public Forquilla getForquillaEsquerra() { return forquillaEsquerra; }
    public void setForquillaEsquerra(Forquilla forquillaEsquerra) { this.forquillaEsquerra = forquillaEsquerra; }

    public Forquilla getForquillaDreta() { return forquillaDreta; }
    public void setForquillaDreta(Forquilla forquillaDreta) { this.forquillaDreta = forquillaDreta; }

    public int getGana() { return gana; }

    private void espera(int minMs, int maxMs) throws InterruptedException {
        Thread.sleep(minMs + rnd.nextInt(maxMs - minMs + 1));
    }

    public void menjar() throws InterruptedException {
        boolean haMenjat = false;

        while (!haMenjat) {
            if (!forquillaEsquerra.isEnUs()) {
                forquillaEsquerra.setEnUs(true);
                System.out.println("Filòsof: " + getName() + " agafa la forquilla esquerra " + forquillaEsquerra.getNumero());

                if (!forquillaDreta.isEnUs()) {
                    forquillaDreta.setEnUs(true);
                    System.out.println("Filòsof: " + getName() + " agafa la forquilla dreta " + forquillaDreta.getNumero());

                    System.out.println("Filòsof: " + getName() + " menja");
                    espera(1000, 2000);

                    forquillaEsquerra.setEnUs(false);
                    forquillaDreta.setEnUs(false);
                    System.out.println("Filòsof: " + getName() + " ha acabat de menjar");

                    gana = 0;
                    haMenjat = true;
                } else {
                    System.out.println("Filòsof: " + getName() + " deixa l'esquerra(" + forquillaEsquerra.getNumero() + ") i espera (dreta ocupada)");
                    forquillaEsquerra.setEnUs(false);
                }
            }

            if (!haMenjat) {
                gana++;
                System.out.println("Filòsof: " + getName() + " gana=" + gana);
                espera(500, 1000);
            }
        }
    }

    public void pensar() throws InterruptedException {
        System.out.println("Filòsof: " + getName() + " pensant");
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