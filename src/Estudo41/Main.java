package Estudo41;

public class Main {
    public static void main(String[] args) {

        Cliente cliente = new Cliente("Paulo Luan Oliveira Cavalcanti", "vip");
        Produto produto = new Produto("NOTEBOOK GAMER", "ELETRONICO", 4500.00);

        Pedido pedido = new Pedido(cliente, produto);
        System.out.println("=============== RESUMO GERAL =============");
        System.out.println("Nome completo: " + cliente.getNomeCompleto());
        System.out.println("Primeiro nome: " + cliente.getPrimiroNome());
        System.out.println("TIPO: " + cliente.getTipo());

        System.out.println("Produto: " + produto.getNome());
        System.out.println("Categoria: " + produto.getCategoria());

        System.out.println("Categoria do produto: " + pedido.verificarCategoria());
        System.out.println("Desconto: " + pedido.verificarDesconto());
        System.out.println("Categoria: " + pedido.calcularPrecoFinal());
        System.out.println("=============== FIM DO RESUMO =============");

    }


}
