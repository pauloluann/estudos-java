package Estudo46;

public class Pedido {
    Cliente cliente;
    Produto produto;
    int quantidade;

    Pedido(Cliente cliente, Produto produto, int quantidade ) {
        this.cliente = cliente;
        this.produto = produto;
        this.quantidade = quantidade;
    }
    public int getQuantidade() {
        return quantidade;
    }
    public Produto getProduto() {
        return produto;
    }
    public Cliente getCliente() {
        return cliente;
    }

}
