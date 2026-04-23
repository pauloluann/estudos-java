package Estudo47;

public class Loja {
    Pedido pedido;

    Loja(Pedido pedido) {
        this.pedido = pedido;
    }

    public double calcularSubtotal() {
        double preco = pedido.getProduto().getPrecoProduto();
        double quantidade = pedido.getQuantidade();
        return preco * quantidade;
    }

    public double calcularTaxa() {
        double subtotal = calcularSubtotal();
        if (pedido.getProduto().getCategoria().equalsIgnoreCase("PRODUTO RARO")) {
            return subtotal * 0.20;
        } else if (pedido.getProduto().getCategoria().equalsIgnoreCase("PRODUTO COMUM")) {
            return subtotal * 0.10;
        } else {
            return 0;
        }
    }

    public double calcularDesconto() {
        double subtotal = calcularSubtotal();

        if (pedido.getCliente().getTipo().equalsIgnoreCase("VIP")) {
            return subtotal * 0.25;
        } else if (pedido.getCliente().getTipo().equalsIgnoreCase("PADRAO")) {
            return subtotal * 0.10;
        } else {
            return 0;
        }

    }

    public double calcularTotal() {
        return calcularSubtotal() + calcularTaxa() - calcularDesconto();
    }

    public String mensagemFinal() {
        if (pedido.getCliente().getTipo().equalsIgnoreCase("VIP") && pedido.getProduto().getCategoria().equalsIgnoreCase("PRODUTO RARO")) {
            return ("SUPER DESCONTO!!");
        } else if (pedido.getCliente().getTipo().equalsIgnoreCase("PADRAO") && pedido.getProduto().getCategoria().equalsIgnoreCase("PRODUTO COMUM")) {
            return ("DESCONTO COMUM");
        } else {
            return ("ZERO DESCONTO");
        }

    }
    public void exibirResumo() {
        double subtotal = calcularSubtotal();
        double taxa = calcularTaxa();
        double desconto = calcularDesconto();
        double total = calcularTotal();
        System.out.println("================ RESUMO DO PEDIDO =====================");
        System.out.println("NOME COMPLETO: " + pedido.getCliente().getNomeCompleto());
        System.out.println("PRIMEIRO NOME: " + pedido.getCliente().getPrimeiroNome());
        System.out.println("IDADE DO CLIENTE: " + pedido.getCliente().getIdade());
        System.out.println("TIPO DE CLIENTE: " + pedido.getCliente().getTipo());
        System.out.println("==========================================================");
        System.out.println("PRODUTO: " + pedido.getProduto().getNome());
        System.out.println("INFORMAÇAO: " + pedido.getProduto().getInformacao());
        System.out.println("QUANTIDADE: " + pedido.getQuantidade());
        System.out.println("==========================================================");
        System.out.println("SUBTOTAL: " + subtotal);
        System.out.println("TAXA: " + taxa);
        System.out.println("DESCONTO: " + desconto);
        System.out.println("TOTAL: " + total);
        System.out.println("==========================================================");
        System.out.println("MENSAGEM FINAL: " + mensagemFinal());

    }
}

