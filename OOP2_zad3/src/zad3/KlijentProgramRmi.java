package zad3;

import java.rmi.Naming;
import java.util.Scanner;

public class KlijentProgramRmi {
    public static void main(String[] args) {
    	String serviceName = "IgraService";
    	String host = "localhost";
    	
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Unesite host (npr. localhost): ");
            String unesenHost = sc.nextLine().trim();
            if (!unesenHost.isEmpty()) host = unesenHost;

            System.out.print("Unesite ime servisa (podrazumevano IgraService): ");
            String unesenServiceName = sc.nextLine().trim();
            if (!unesenServiceName.isEmpty()) serviceName = unesenServiceName;

            String url = "rmi://" + host + ":1099/" + serviceName;
            IgraService igra = (IgraService) Naming.lookup(url);
            System.out.println("Povezano na server: " + url);

            System.out.println("Dozvoljeni potezi: 0=KAMEN, 1=PAPIR, 2=MAKAZE, 3=GUSTER, 4=SPOK");
            System.out.println("Pravila:");
            System.out.println("  - KAMEN lomi MAKAZE i GUSTERA");
            System.out.println("  - PAPIR pokriva KAMEN i SPOKA");
            System.out.println("  - MAKAZE seku PAPIR i GUSTERA");
            System.out.println("  - GUSTER jede PAPIR i SPOKA");
            System.out.println("  - SPOK unistava KAMEN i MAKAZE");

            boolean novaIgra = true;
            while (novaIgra) {
                igra.resetIgre();
                while (true) {
                    System.out.print("Unesite potez (0-4): ");
                    int potez;
                    try {
                        potez = Integer.parseInt(sc.nextLine().trim());
                        if (potez < 0 || potez > 4) {
                            System.out.println("Neispravan unos!");
                            continue;
                        }
                    } catch (Exception e) {
                        System.out.println("Morate uneti broj 0-4!");
                        continue;
                    }

                    String odgovor = igra.odigrajPotez(potez);
                    System.out.println(odgovor);

                    if (odgovor.contains("(KRAJ)")) break;
                }

                System.out.print("Zelite li novu igru? (da/ne): ");
                String opet = sc.nextLine().trim().toLowerCase();
                novaIgra = opet.equals("da");
            }

            System.out.println("Kraj klijentskog programa.");
        } catch (java.rmi.NotBoundException e) {
            System.out.println("Servis '" + serviceName + "' nije registrovan na serveru " + host + ".");
        }catch (java.rmi.RemoteException e) {
            System.out.println("Server nije dostupan na hostu " + host + ". Proverite da li je pokrenut.");
        }catch (Exception e) {
            e.printStackTrace();
        }
    }
}
