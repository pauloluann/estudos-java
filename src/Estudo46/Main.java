package Estudo46;

public class Main {
    public static void main(String[] args) {

        Cliente cliente = new Cliente("Paulo Luan oliveira Cavalcanti", "VIP");
        Produto produto = new Produto("NOTEBOOK GAMER", "ELETRONICO", 4650.00);
        Pedido pedido = new Pedido(cliente, produto, 2);

        Loja loja = new Loja(pedido);

        loja.exibirResumo();
    }
}
