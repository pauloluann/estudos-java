package Estudo27;

public class Produto {
    String nome;
    double preço;
    boolean disponivel;

    Produto (String nome, double preço, boolean disponivel) {
        this.nome = nome;
        this.preço = preço;
        this.disponivel = disponivel;

    }

    public String getNome() {
        return nome;

    }
    public double getPreço() {
        return preço;
    }
    public boolean isDisponivel() {
        return disponivel;
    }
}
