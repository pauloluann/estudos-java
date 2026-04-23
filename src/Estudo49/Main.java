package Estudo49;

public class Main {
    public static void main(String[] args) {

        Cliente cliente = new Cliente("Paulo Luan Oliveira Cavalcanti", "VIP");
        System.out.println("=================== RESUMO OFICINA =========================");
        System.out.println("NOME: " + cliente.getNomeCompleto());
        System.out.println("PRIMEIRO NOME: " + cliente.getPrimeiroNome());
        System.out.println("TIPO: " + cliente.getTipo());
        System.out.println("============================================================");

        Servico servico1 = new Servico("LIMPEZA DO CARTER", 450, "MOTOR");
        Servico servico2 = new Servico("TROCA DE OLEO", 300, "MOTOR");
        Servico servico3 = new Servico("LAVAGEM COMPLETA", 250, "FORA DO VEICULO" );



        OrdemServico ordemServico1 = new OrdemServico(cliente, servico1, 3);
        OrdemServico ordemServico2 = new OrdemServico(cliente, servico2, 2);
        OrdemServico ordemServico3 = new OrdemServico(cliente, servico3, 5);

        OrdemServico[] ordens = {ordemServico1, ordemServico2, ordemServico3};

        for (int i = 0; i < ordens.length; i++) {
            Oficina oficina = new Oficina(ordens[i]);
            System.out.println((i + 1) + " - " + ordens[i].getServico().getNomeServico() + " | Qtd: " + ordens[i].getQuantidade() + " | Total: " + oficina.calcularTotal());

            System.out.println("-----------------------------------------------------------");

            System.out.println("SUBTOTAL: " + oficina.calcularSubtotal() + " | TAXA: " + oficina.calcularTaxa() + " | DESCONTO: " + oficina.calcularDesconto() + " | DESCONTO: " + oficina.calcularDesconto());

            System.out.println("============================================================");
        }
        Oficina oficina = new Oficina(ordens[0]);
        System.out.println("MENSAGEM FINAL: " + oficina.mensagemFinal() );

        System.out.println("============================================================");
    }
}
