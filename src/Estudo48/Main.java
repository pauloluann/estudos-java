package Estudo48;

public class Main {
    public static void main(String[] args) {

        Cliente cliente = new Cliente("paulo luan oliveira cavalcanti", "Vip");
        System.out.println("================= RESUMO BIBLIOTECA ===================");
        System.out.println("NOME: " + cliente.getNome());
        System.out.println("PRIMEIRO NOME: " + cliente.getPrimeiroNome());
        System.out.println("TIPO: " + cliente.getTipo());
        System.out.println("==================================================");



        Livro livro1 = new Livro("MAIS ESPERTO QUE O DIABO", 36.00, "Raro");
        Livro livro2 = new Livro("O HOMEM MAIS RICO DA BABILONIA",55.00, "PADRAO");
        Livro livro3 = new Livro("QUEM PENSA ENRIQUECE", 77.00, "Raro");

        Pedido pedido1 = new Pedido(cliente, livro1, 2);
        Pedido pedido2 = new Pedido(cliente, livro2, 4);
        Pedido pedido3 = new Pedido(cliente, livro3, 3);



        Pedido[] pedidos = {pedido1, pedido2, pedido3};

        for (int i = 0; i < pedidos.length; i++) {
            Loja loja = new Loja(pedidos[i]);
            System.out.println((1 + i) + " - " + pedidos[i].getLivro().getNome() + " | Quantidade:  " + pedidos[i].getQuantidade() + " | Total: R$ " + loja.calcularTotal());


        }
        System.out.println("==================================================");
        for (int i = 0; i < pedidos.length; i++) {
            Loja loja = new Loja(pedidos[i]);
            System.out.println((1 + i) + " - SUBTOTAL: " + loja.calcularSubtotal() + " | TAXA: " + loja.calcularTaxa() + " | DESCONTO: " + loja.calcularDesconto() + " | TOTAL: " + loja.calcularTotal());

        }
        System.out.println("==================================================");
        MensagemFinal mensagemFinal = new MensagemFinal(cliente);
        mensagemFinal.exibirmensagemFinal();



    }

}
