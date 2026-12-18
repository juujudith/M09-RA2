public class Taula {
    private Filosof[] comensals;
    private Forquilla[] forquilles;

    public static void main(String[] args) {
        Taula taula = new Taula(4);
        taula.showTaula();
        System.out.println("-----------------------------");
        taula.cridarATaula();
    }

    public Taula(int numFilosofs) {
        comensals = new Filosof[numFilosofs];
        forquilles = new Forquilla[numFilosofs];

        for (int i = 0; i < numFilosofs; i++) {
            forquilles[i] = new Forquilla(i);
        }
        for (int i = 0; i < numFilosofs; i++) {
            comensals[i] = new Filosof("Fil" + i, forquilles[i], forquilles[(i + 1) % numFilosofs]);
        }
    }

    public void showTaula() {
        for (int i = 0; i < comensals.length; i++) {
            int esq = i;
            int dret = (i + 1) % comensals.length;
            System.out.println("Comensal:" + comensals[i].getName() + " esq:" + esq + " dret:" + dret);
        }
    }

    public void cridarATaula() {
        for (Filosof f : comensals) {
            f.start();
        }
    }
}