package biblioteca.modelo;

import java.io.Serializable;
import java.time.LocalDate;

public class Emprestimo implements Serializable {
    private Livro livro;
    private Membro membro;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;

    public Emprestimo(Livro livro, Membro membro, LocalDate dataEmprestimo, LocalDate dataDevolucao) {
        this.livro = livro;
        this.membro = membro;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucao = dataDevolucao;
    }

    public Livro getLivro() { return livro; }
    public Membro getMembro() { return membro; }
    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public LocalDate getDataDevolucao() { return dataDevolucao; }

    @Override
    public String toString() {
        return "Emprestimo{livro=" + livro.getTitulo() + ", membro=" + membro.getNome() +
                ", dataEmprestimo=" + dataEmprestimo + ", dataDevolucao=" + dataDevolucao + "}";
    }
}
