package Estudo49;

public class Servico {
    String nomeServico;
    double preco;
    String categoria;

    Servico(String nomeServico, double preco, String categoria) {
        this.nomeServico = nomeServico;
        this.preco = preco;
        this.categoria = categoria;
    }
    public String getNomeServico() {
        return nomeServico;
    }
    public double getPreco() {
        return preco;
    }
    public String getCategoria() {
        return categoria;
    }
}
