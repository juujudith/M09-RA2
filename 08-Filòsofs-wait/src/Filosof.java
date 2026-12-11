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

    
}