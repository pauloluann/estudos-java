package Estudo46;

public class Produto {
    String nome;
    String categoria;
    double preco;

    Produto(String nome, String categoria, double preco ) {
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
    }
    public String getNome() {
        return nome;
    }
    public String getCategoria() {
        return categoria;
    }
    public double getPreco() {
        return preco;
    }
}
