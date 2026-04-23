package Estudo44;

public class Cinema {
    Compra compra;

    Cinema(Compra compra) {
        this.compra = compra;
    }

    public double calcularSubtotal() {
        double preco = compra.getIngresso().getPreco();
        int quantidade = compra.getQuantidade();
        return preco * quantidade;
    }

    public double calcularTaxaExtra() {
        double taxa = calcularSubtotal();
        if (compra.getIngresso().getTipo().equalsIgnoreCase("3D")) {
            return taxa * 0.20;
        } else {
            return taxa * 0.10;
        }

    }

    public double calcularDesconto() {
        double subtotal = calcularSubtotal();
        if (compra.getCliente().getTipo().equalsIgnoreCase("VIP") && subtotal > 100) {
            return subtotal * 0.15;
        } else if (compra.getCliente().getTipo().equalsIgnoreCase("VIP") && subtotal <= 100) {
            return subtotal * 0.05;
        } else {
            return 0;
        }
    }

    public double calcularTotal() {
        return calcularSubtotal() + calcularTaxaExtra() - calcularDesconto();
    }
    public String verificarMensagem() {
        if (compra.getCliente().getTipo().equalsIgnoreCase("VIP") && compra.getIngresso().getTipo().equalsIgnoreCase("3D")) {
            return ("Experiencia VIP em 3D");
        } else if (compra.getCliente().getTipo().equalsIgnoreCase("VIP") && compra.getIngresso().getTipo().equalsIgnoreCase("2D")) {
            return ("Experiencia VIP");
        } else {
            return ("Compra comum");
        }

    }
    public void exibirResumo() {
        System.out.println("============= RESUMO CINEMA ==================");
        System.out.println("CLIENTE: " + compra.cliente.getNomeCompleto());
        System.out.println("PRIMEIRO NOME: " + compra.cliente.getPrimeiroNome());
        System.out.println("TIPO: " + compra.cliente.getTipo());
        System.out.println("FILME: " + compra.ingresso.getFilme());
        System.out.println("QUANTIDADE: " + compra.getQuantidade());
        System.out.println("===============================================");
        System.out.println("SUBTOTAL: " + calcularSubtotal());
        System.out.println("TAXA: " + calcularTaxaExtra());
        System.out.println("DESCONTO: " + calcularDesconto());
        System.out.println("TOTAL: " + calcularTotal());
        System.out.println("===============================================");
        System.out.println("MENSAGEM FINAL: " + verificarMensagem());

    }
}


