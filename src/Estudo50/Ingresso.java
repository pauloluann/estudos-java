package Estudo50;

public class Ingresso {
    Cliente cliente;
    Filme filme;
    int quantidade;

    Ingresso(Cliente cliente, Filme filme, int quantidade) {
        this.cliente = cliente;
        this.filme = filme;
        this.quantidade = quantidade;
    }

    public Cliente getCliente() {
        return cliente;
    }
    public Filme getFilme() {
        return filme;
    }
    public int getQuantidade() {
        return quantidade;
    }
}


