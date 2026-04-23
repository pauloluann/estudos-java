package Estudo40;

public class Main {
    public static void main(String[] args) {

    Cliente cliente = new Cliente("Paulo Luan Oliveira Cavalcanti", "VIP");

    Atendimento atendimento = new Atendimento(cliente);

        System.out.println("NOME COMPLETO: " + cliente.getNomeCompleto());
        System.out.println("PRIMEIRO NOME: " + cliente.getPrimeiroNome());
        System.out.println("TIPO: " + cliente.getTipo());
        System.out.println("Resultado do atendimento: " + atendimento.verificarPrioridade());


    }
}
