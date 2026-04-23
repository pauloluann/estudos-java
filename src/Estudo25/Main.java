package Estudo25;

public class Main {
    public static void main(String[] args) {


        Cliente cliente = new Cliente("Paulo Luan Oliveira Cavalcanti", 5);
        Pedido pedido1 = new Pedido("PIZZA", 55.00, 3);
        Pedido pedido2 = new Pedido("LASANHA", 60.00, 2);
        Pedido pedido3 = new Pedido("TORTA", 33.00, 5);

        Pedido[] pedidos = {pedido1, pedido2, pedido3};

        for (int i = 0; i < pedidos.length; i++) {
            System.out.println((i + 1) + " - " + pedidos[i].getDescriçao() + " | Qtd:  " + pedidos[i].getQuantidade() + " | Total: " + pedidos[i].calcularTotal());

        }
        ContaRestaurante conta = new ContaRestaurante(cliente, pedido1, pedido2, pedido3);

        conta.exibirResumo();

        }
    }

