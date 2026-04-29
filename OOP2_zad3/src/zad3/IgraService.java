package zad3;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface IgraService extends Remote {
    String odigrajPotez(int potez) throws RemoteException;
    void resetIgre() throws RemoteException;
}
