package biblioteca.remote;

import biblioteca.modelo.*;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface Biblioteca extends Remote {

    // Livro
    void cadastrarLivro(Livro livro) throws RemoteException;
    Livro buscarLivro(int id) throws RemoteException;
    List<Livro> listarLivros() throws RemoteException;

    // Membro
    void cadastrarMembro(Membro membro) throws RemoteException;
    Membro buscarMembro(int id) throws RemoteException;
    List<Membro> listarMembros() throws RemoteException;

    // Empréstimos
    void registrarEmprestimo(int idLivro, int idMembro) throws RemoteException;
    void devolverLivro(int idLivro) throws RemoteException;
    List<Emprestimo> listarEmprestimos() throws RemoteException;
}
