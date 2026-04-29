package zad3;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Random;

public class IgraServiceImpl extends UnicastRemoteObject implements IgraService {

    private int poeniIgrac;
    private int poeniServer;
    private final int DO_POBEDE = 3;
    private Random rand;

    public IgraServiceImpl() throws RemoteException {
        super();
        rand = new Random();
        resetIgre();
    }

    @Override
    public synchronized String odigrajPotez(int potez) throws RemoteException {
        Potez potezIgrac = Potez.fromInt(potez);
        Potez potezServer = Potez.fromInt(rand.nextInt(5));
        Rezultat rezultat = Potez.odrediRezultat(potezIgrac, potezServer);

        switch (rezultat) {
        	case POBEDA:
        		poeniIgrac++;
        		break;
        	case PORAZ:
        		poeniServer++;
        		break;
        	default:
        		break;
        }

        String poruka = "Igrac: " + potezIgrac + " | Server: " + potezServer + " -> " + rezultat +
                " | Rezultat " + poeniIgrac + ":" + poeniServer;

        if (poeniIgrac == DO_POBEDE) {
            poruka += " (KRAJ)\n>>> Pobedili ste!";
        } else if (poeniServer == DO_POBEDE) {
            poruka += " (KRAJ)\n>>> Izgubili ste!";
        }

        return poruka;
    }

    @Override
    public synchronized void resetIgre() throws RemoteException {
        poeniIgrac = 0;
        poeniServer = 0;
    }
}
