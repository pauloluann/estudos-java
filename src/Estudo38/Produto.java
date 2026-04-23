package Estudo38;

public class Produto {
    String nome;
    String categoria;

    Produto(String nome, String categoria) {
        this.nome = nome;
        this.categoria = categoria;

    }
    public String getNome() {
        return nome;
    }
    public String getCategoria() {
        return categoria;
    }

}
