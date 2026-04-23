package Estudo47;

public class Main  {
    public static void main(String[] args) {

        Cliente cliente = new Cliente("paulo luan oliveira cavalcanti", 22, "PADRAO");
        Produto produto = new Produto("PC GAMER", "GTX4050 TI", "PRODUTO RARO", 6500.00);
        Pedido pedido = new Pedido(cliente, produto, "22:00", 3);

        Loja loja = new Loja(pedido);

        loja.exibirResumo();


    }
}
