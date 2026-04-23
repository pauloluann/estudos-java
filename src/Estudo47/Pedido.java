package Estudo47;

public class Pedido {
    Cliente cliente;
    Produto produto;
    String horaPedido;
    int quantidade;


    Pedido(Cliente cliente ,Produto produto, String horaPedido, int quantidade) {
        this.cliente = cliente;
        this.produto = produto;
        this.horaPedido = horaPedido;
        this.quantidade = quantidade;
    }
    public Produto getProduto() {
        return produto;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public String getHoraPedido() {
        return horaPedido;
    }

    public int getQuantidade() {
        return quantidade;
    }

}
