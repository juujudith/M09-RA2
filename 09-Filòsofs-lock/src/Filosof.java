import java.util.Random;

public class Filosof extends Thread {
    private long iniciGana;
    private long fiGana;
    private long gana;
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private Random random = new Random();

    public Filosof(String nom, Forquilla esquerra, Forquilla dreta) {
        super(nom);
        this.forquillaEsquerra = esquerra;
        this.forquillaDreta = dreta;
        resetGana();
    }

    public long calcularGana() {
        fiGana = System.currentTimeMillis();
        gana = (fiGana - iniciGana) / 1000;
        return gana;
    }

    public void resetGana() {
        iniciGana = System.currentTimeMillis();
        gana = 0;
    }

    public void agafarForquillaEsquerra() {
        forquillaEsquerra.agafar();
    }

    public void agafarForquillaDreta() {
        forquillaDreta.agafar();
    }

    public void agafarForquilles() {
        agafarForquillaEsquerra();
        agafarForquillaDreta();
        System.out.println(getName() + " té forquilles esq(" + forquillaEsquerra.getNum() + ") dreta(" + forquillaDreta.getNum() + ")");
    }

    public void dixarForquilles() {
        System.out.println(getName() + " deixa les forquilles");
        forquillaDreta.deixar();
        forquillaEsquerra.deixar();
    }

    public void esperar() {
        try {
            Thread.sleep(1000 + random.nextInt(1001));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void menjar() {
        agafarForquilles();
        calcularGana();
        System.out.println(getName() + " menja amb gana " + gana);
        esperar();
        System.out.println(getName() + " ha acabat de menjar");
        resetGana();
        dixarForquilles();
    }

    public void pensar() {
        iniciGana = System.currentTimeMillis();
        System.out.println(getName() + " pensant");
        esperar();
    }

    @Override
    public void run() {
        while (true) {
            menjar();
            pensar();
        }
    }
}