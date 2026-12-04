import java.util.ArrayList;
import java.util.List;

public class Esdeveniment {

    private final List<Assistent> assistents = new ArrayList<>();
    private int placesDisponibles;

    public Esdeveniment(int placesMaximes) {
        this.placesDisponibles = placesMaximes;
    }

    public synchronized void ferReserva(Assistent a) throws InterruptedException {
        while (placesDisponibles == 0) {
            wait();
        }
        assistents.add(a);
        placesDisponibles--;
        System.out.println(a.getNom() + " ha fet una reserva. Places disponibles: " + placesDisponibles);
    }

    public synchronized void cancelaReserva(Assistent a) {
        if (assistents.remove(a)) {
            placesDisponibles++;
            System.out.println(a.getNom() + " ha cancel·lat una reserva. Places disponibles: " + placesDisponibles);
            notifyAll();
        } else {
            System.out.println(a.getNom() + " no ha pogut cancel·lar una reserva inexistent. Places disponibles: "
                    + placesDisponibles);
        }
    }
}
