package Estudo48;

public class Loja {
    Pedido pedido;

    Loja(Pedido pedido) {
        this.pedido = pedido;

    }

    public double calcularSubtotal() {
        double preco = pedido.getLivro().getPreco();
        int quantidade = pedido.getQuantidade();
        return preco * quantidade;
    }

    public double calcularTaxa() {
        double subtotal = calcularSubtotal();
        if (pedido.getLivro().getCategoria().equalsIgnoreCase("Raro")) {
            return subtotal * 0.30;
        } else {
            return 0;
        }
    }

    public double calcularDesconto() {
        double subtotal = calcularSubtotal();
        if (pedido.getCliente().getTipo().equalsIgnoreCase("VIP")) {
            return subtotal * 0.20;
        } else {
            return 0;

        }

    }

    public double calcularTotal() {
        return calcularSubtotal() + calcularTaxa() - calcularDesconto();
    }

}
