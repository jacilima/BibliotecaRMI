package biblioteca.modelo;

import java.io.Serializable;

public class Membro implements Serializable {
    private int id;
    private String nome;
    private String telefone;
    private String endereco;

    public Membro(int id, String nome, String telefone, String endereco) {
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.endereco = endereco;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getTelefone() { return telefone; }
    public String getEndereco() { return endereco; }

    @Override
    public String toString() {
        return "Membro{id=" + id + ", nome='" + nome + "', telefone='" + telefone +
                "', endereco='" + endereco + "'}";
    }
}
