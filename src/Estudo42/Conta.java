package Estudo42;

public class Conta {
    Cliente cliente;
    Prato prato;

    Conta(Cliente cliente, Prato prato) {
        this.cliente = cliente;
        this.prato = prato;
    }
    public double calcularTaxaServico() {
        double preco = prato.getPreco();
        if (prato.getTipo().equalsIgnoreCase("COMIDA")) {
            return preco * 0.10;
        } else {
            return preco * 0.05;

        }
    }
    public double calcularDesconto() {
        double preco = prato.getPreco();
        if(cliente.getTipo().equalsIgnoreCase("VIP")) {
            return preco * 0.05;
        } else {
            return 0;
        }

    }
    public double calcularTotal() {
        double preco = prato.getPreco();
        double desconto = calcularDesconto();
        return preco + calcularTaxaServico() - desconto;
    }
    public void exibirResumo() {
        System.out.println("Nome do cliente: " + cliente.getNomeCompleto());
        System.out.println("Primeiro nome do cliente: " + cliente.getPrimeiroNome());

        System.out.println("Nome do prato: " + prato.getNome());
        System.out.println("Preço do prato: " + prato.getPreco());
        System.out.println("Tipo do prato: " + prato.getTipo());

        System.out.println("TAXA DE SERVICO: " + calcularTaxaServico());
        System.out.println("DESCONTO: " + calcularDesconto());
        System.out.println("TOTAL: " + calcularTotal());
    }

}
