package Estudo46;

public class Loja {
    Pedido pedido;

    Loja(Pedido pedido) {
        this.pedido = pedido;
    }
    public double calcularSubtotal() {
        double preco = pedido.getProduto().getPreco();
        double quantidade = pedido.getQuantidade();
        return preco * quantidade;

    }
    public double calcularFrete() {
        double subtotal = calcularSubtotal();
        if(pedido.produto.getCategoria().equalsIgnoreCase("ELETRONICO")) {
            return subtotal * 0.20;
        } else {
            return subtotal * 0.10;
        }
    }
    public double calcularDesconto() {
        double subtotal = calcularSubtotal();
        if(pedido.getCliente().getTipo().equalsIgnoreCase("VIP")) {
            return subtotal * 0.15;
        } else {
            return 0;
        }
    }
    public double calcularTotal() {
        return calcularSubtotal() + calcularFrete() - calcularDesconto();
    }
    public String verificarMensagem() {
        if(pedido.getCliente().getTipo().equalsIgnoreCase("VIP") && pedido.getProduto().getCategoria().equalsIgnoreCase("ELETRONICO")) {
            return ("COMPRA PREMIUM COM BENEFICIO ESPECIAL");
        } else {
            return ("COMPRA PADRAO");
        }

    }
    public void exibirResumo() {
        System.out.println("CLIENTE: " + pedido.cliente.getNomeCompleto());
        System.out.println("PRIMEIRO NOME: " + pedido.cliente.getPrimeiroNome());
        System.out.println("TIPO DE CLIENTE: " + pedido.cliente.getTipo());

        System.out.println("NOME DO PRODUTO: " + pedido.produto.getNome());
        System.out.println("CATEGORIA DO PRODUTO: " + pedido.produto.getCategoria());
        System.out.println("PREÇO DO PRODUTO: " + pedido.produto.getPreco());


        System.out.println("SUBTOTAL: " + calcularSubtotal());
        System.out.println("FRETE: " + calcularFrete());
        System.out.println("DESCONTO " + calcularDesconto());
        System.out.println("TOTAL: " + calcularTotal());
        System.out.println("MENSAGEM FINAL: " + verificarMensagem());
    }

}
