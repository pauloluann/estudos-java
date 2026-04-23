package Estudo43;

public class Entrega {
    Cliente cliente;
    Pedido pedido;

    Entrega(Cliente cliente, Pedido pedido) {
        this.cliente = cliente;
        this.pedido = pedido;
    }
    public double calcularFrete() {
        double valor = pedido.getValor();

        if(pedido.getTipo().equalsIgnoreCase("EXPRESSO")) {
            return valor * 0.20;
        } else {
            return valor * 0.10;
        }
    }
    public double calcularDesconto() {
        double valor = pedido.getValor();

        if(cliente.getTipo().equalsIgnoreCase("VIP")) {
            return valor * 0.50;
        } else {
            return 0;
        }
    }
    public double calcularTotal() {
        return pedido.getValor() + calcularFrete() - calcularDesconto();
    }
    public void exibirResumo() {
        System.out.println("NOME DO CLIENTE: " + cliente.getNomeCompleto());
        System.out.println("PRIMEIRO NOME: " + cliente.getPrimeiroNome());
        System.out.println("CIDADE: " + cliente.getCidade());
        System.out.println("TIPO: " + cliente.getTipo());

        System.out.println("FRETE: " + calcularFrete());
        System.out.println("DESCONTO: " + calcularDesconto());
        System.out.println("TOTAL: " + calcularTotal());

    }
}

