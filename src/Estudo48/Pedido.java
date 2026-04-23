package Estudo48;

public class Pedido {
    Cliente cliente;
    Livro livro;
    int quantidade;

    Pedido(Cliente cliente, Livro livro, int quantidade) {
        this.cliente = cliente;
        this.livro = livro;
        this.quantidade = quantidade;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public Livro getLivro() {
        return livro;
    }
    public int getQuantidade() {
        return quantidade;
    }
}
