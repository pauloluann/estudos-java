package Estudo25;

public class Pedido {
    String descriçao;
    double valor;
    int quantidade;

    Pedido(String descriçao, double valor, int quantidade) {
        this.descriçao = descriçao;
        this.valor = valor;
        this.quantidade = quantidade;

    }
    public String getDescriçao() {
        return descriçao;
    }
    public double calcularTotal() {
        return valor * quantidade;
    }
    public int getQuantidade() {
        return quantidade;
    }
}
