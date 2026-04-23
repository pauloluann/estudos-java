package Estudo25;

public class ContaRestaurante {
    Cliente cliente;
    Pedido pedido1;
    Pedido pedido2;
    Pedido pedido3;

    ContaRestaurante(Cliente cliente, Pedido pedido1, Pedido pedido2, Pedido pedido3) {
        this.cliente = cliente;
        this.pedido1 = pedido1;
        this.pedido2 = pedido2;
        this.pedido3 = pedido3;

    }

    public double calcularSubtotal() {
        return pedido1.calcularTotal() + pedido2.calcularTotal() + pedido3.calcularTotal();
    }

    public double calcularTaxa() {
        if (calcularSubtotal() > 100) {
            return 10;
        } else {
            return 5;
        }
    }

    public double calcularDesconto() {
        if (cliente.getPrimeiroNome().toUpperCase().charAt(0) == 'A') {
            return 10;
        } else {
            return 0;
        }
    }

    public double calcularValorFinal() {
        return calcularSubtotal() + calcularTaxa() - calcularDesconto();
    }
    public void exibirResumo() {
        System.out.println("=========================================");

        System.out.println("Cliente: " + cliente.nomeMIUSCULO());
        System.out.println("Primeiro nome: " + cliente.getPrimeiroNome());
        System.out.println("Mesa: " + cliente.getMesa());


    }
}

