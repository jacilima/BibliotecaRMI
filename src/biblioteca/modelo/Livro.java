package biblioteca.modelo;

import java.io.Serializable;

public class Livro implements Serializable {
    private int id;
    private String titulo;
    private String autor;
    private int ano;
    private String editora;

    public Livro(int id, String titulo, String autor, int ano, String editora) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.editora = editora;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getAno() { return ano; }
    public String getEditora() { return editora; }

    @Override
    public String toString() {
        return "Livro{id=" + id + ", titulo='" + titulo + "', autor='" + autor +
                "', ano=" + ano + ", editora='" + editora + "'}";
    }
}
