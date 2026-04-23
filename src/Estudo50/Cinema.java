package Estudo50;

public class Cinema {
    Ingresso ingresso;

    Cinema(Ingresso ingresso) {
        this.ingresso = ingresso;
    }

    public double calcularSubtotal() {
        double preco = ingresso.getFilme().getPreco();
        double quantidade = ingresso.getQuantidade();
        return preco * quantidade;

    }

    public double calcularTaxaExtra() {
        double subtotal = calcularSubtotal();
        if (ingresso.getFilme().getTipo().equalsIgnoreCase("3D")) {
            return subtotal * 0.20;
        } else {
            return subtotal * 0.10;
        }
    }

    public double calcularDesconto() {
        double subtotal = calcularSubtotal();
        if (ingresso.getCliente().getTipo().equalsIgnoreCase("VIP") && subtotal > 100) {
            return subtotal * 0.15;
        } else if (ingresso.getCliente().getTipo().equalsIgnoreCase("VIP") && subtotal <= 100) {
            return subtotal * 0.05;
        } else {
            return 0;
        }
    }

    public double calcularTotal() {
        return calcularSubtotal() + calcularTaxaExtra() - calcularDesconto();
    }

    public String mensagemFinal() {
        if (ingresso.getCliente().getTipo().equalsIgnoreCase("VIP") && ingresso.getFilme().getTipo().equalsIgnoreCase("3D")) {
            return ("Experiência VIP 3D");
        } else if(ingresso.getCliente().getTipo().equalsIgnoreCase("VIP")) {
            return ("Experiência VIP");
        } else {
            return ("Sessão comum");
        }
    }
}