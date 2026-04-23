package Estudo43;

public class Pedido {
    String descricao;
    double valor;
    String tipo;

    Pedido(String descricao, double valor, String tipo) {
        this.descricao = descricao;
        this.valor = valor;
        this.tipo = tipo;
    }
    public String getDescricao() {
        return descricao;
    }
    public double getValor() {
        return valor;
    }
    public String getTipo() {
        return tipo;
    }
}
