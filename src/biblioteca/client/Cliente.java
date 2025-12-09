package biblioteca.client;

import biblioteca.remote.Biblioteca;
import biblioteca.modelo.*;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Cliente {

    public static void main(String[] args) {

        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            Biblioteca biblioteca = (Biblioteca) registry.lookup("BibliotecaService");

            // Cadastrar livro
            biblioteca.cadastrarLivro(new Livro(1, "Dom Casmurro", "Machado de Assis", 1899, "Record"));
            biblioteca.cadastrarLivro(new Livro(1, "Dom Casmurro", "Machado de Assis", 1899, "Record"));

            // Cadastrar membro
            biblioteca.cadastrarMembro(new Membro(1, "João Silva", "99999-9999", "Rua A, 123"));
            biblioteca.cadastrarMembro(new Membro(2, "Ana Silva", "99999-99909", "Rua A, 123"));

            // Registrar empréstimo
            biblioteca.registrarEmprestimo(1, 1);
            biblioteca.registrarEmprestimo(1, 2);

            // Listar empréstimos
            System.out.println(biblioteca.listarEmprestimos());

            // Devolver livro
            biblioteca.devolverLivro(1);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
