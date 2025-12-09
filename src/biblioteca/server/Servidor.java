package biblioteca.server;

import biblioteca.remote.Biblioteca;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Servidor {

    public static void main(String[] args) {
        try {
            Biblioteca biblioteca = new BibliotecaImpl();

            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("BibliotecaService", biblioteca);

            System.out.println("Servidor RMI pronto!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
