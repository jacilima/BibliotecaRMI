package biblioteca.server;

import biblioteca.remote.Biblioteca;
import biblioteca.modelo.*;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BibliotecaImpl extends UnicastRemoteObject implements Biblioteca {

    private List<Livro> livros = new ArrayList<>();
    private List<Membro> membros = new ArrayList<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();

    protected BibliotecaImpl() throws RemoteException {
        super();
    }

    // LIVROS
    @Override
    public void cadastrarLivro(Livro livro) throws RemoteException {
        livros.add(livro);
        System.out.println("Livro cadastrado: " + livro);
    }

    @Override
    public Livro buscarLivro(int id) throws RemoteException {
        return livros.stream().filter(l -> l.getId() == id).findFirst().orElse(null);
    }

    @Override
    public List<Livro> listarLivros() throws RemoteException {
        return livros;
    }

    // MEMBROS
    @Override
    public void cadastrarMembro(Membro membro) throws RemoteException {
        membros.add(membro);
        System.out.println("Membro cadastrado: " + membro);
    }

    @Override
    public Membro buscarMembro(int id) throws RemoteException {
        return membros.stream().filter(m -> m.getId() == id).findFirst().orElse(null);
    }

    @Override
    public List<Membro> listarMembros() throws RemoteException {
        return membros;
    }

    // EMPRÉSTIMOS
    @Override
    public void registrarEmprestimo(int idLivro, int idMembro) throws RemoteException {
        Livro livro = buscarLivro(idLivro);
        Membro membro = buscarMembro(idMembro);

        if (livro == null)
            throw new RemoteException("Livro não encontrado!");

        if (membro == null)
            throw new RemoteException("Membro não encontrado!");

        Emprestimo emp = new Emprestimo(livro, membro, LocalDate.now(), null);
        emprestimos.add(emp);

        System.out.println("Empréstimo registrado: " + emp);
    }

    @Override
    public void devolverLivro(int idLivro) throws RemoteException {
        for (Emprestimo e : emprestimos) {
            if (e.getLivro().getId() == idLivro && e.getDataDevolucao() == null) {
                emprestimos.remove(e);
                System.out.println("Livro devolvido: " + e.getLivro().getTitulo());
                return;
            }
        }
        throw new RemoteException("Livro não está emprestado!");
    }

    @Override
    public List<Emprestimo> listarEmprestimos() throws RemoteException {
        return emprestimos;
    }
}
