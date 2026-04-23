package Estudo50;

public class Filme {
    String nome;
    String tipo;
    double preco;

    Filme( String nome, String tipo, double preco) {
        this.nome = nome;
        this.tipo = tipo;
        this.preco = preco;
    }
    public String getNome() {
        return nome;
    }
    public String getTipo() {
        return tipo;
    }
    public double getPreco() {
        return preco;
    }
}
