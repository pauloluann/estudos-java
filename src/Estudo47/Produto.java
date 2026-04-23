package Estudo47;

public class Produto {
    String nome;
    String informacao;
    String categoria;
    double precoProduto;

    Produto(String nome, String informacao, String categoria, double precoProduto) {
        this.nome = nome;
        this.informacao = informacao;
        this.categoria = categoria;
        this.precoProduto = precoProduto;
    }
    public String getNome() {
        return nome;
    }
    public String getInformacao() {
        return informacao;
    }
    public String getCategoria() {
        return categoria;
    }
    public double getPrecoProduto() {
        return precoProduto;
    }

}
