package zad3;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class ServerProgramRmi {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);
            IgraService igra = new IgraServiceImpl();
            Naming.rebind("IgraService", igra);
            System.out.println("RMI server je spreman. Objekt je registrovan kao \"IgraService\".");
            System.out.println("Igra ide do 3 poena. Dozvoljene vrednosti poteza su: 0=KAMEN, 1=PAPIR, 2=MAKAZE, 3=GUSTER, 4=SPOK.");          
           
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
