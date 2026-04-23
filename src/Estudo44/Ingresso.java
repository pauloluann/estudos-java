package Estudo44;

public class Ingresso {
    String filme;
    String tipo;
    double preco;

    Ingresso(String filme, String tipo, double preco) {
        this.filme = filme;
        this.tipo = tipo;
        this.preco = preco;
    }
    public String getFilme() {
        return filme;
    }
    public String getTipo() {
        return tipo;
    }
    public double getPreco() {
        return preco;
    }

}
