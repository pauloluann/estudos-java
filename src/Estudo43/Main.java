package Estudo43;

public class Main {
    public static void main(String[] args) {

        Cliente cliente = new Cliente("PAULO LUAN OLIVEIRA CAVALCANTI", "ARCOVERDE", "VIP");
        Pedido pedido = new Pedido("NOTEBOOK", 5050.00, "ACER");

        Entrega entrega = new Entrega(cliente, pedido);

        entrega.exibirResumo();

    }
}
