package Estudo44;

public class Compra {
    Cliente cliente;
    Ingresso ingresso;
    int quantidade;

    Compra(Cliente cliente, Ingresso ingresso, int quantidade) {
        this.cliente = cliente;
        this.ingresso = ingresso;
        this.quantidade = quantidade;

    }
    public Cliente getCliente() {
        return cliente;
    }
    public Ingresso getIngresso() {
        return ingresso;
    }
    public int getQuantidade() {
        return quantidade;
    }


}
