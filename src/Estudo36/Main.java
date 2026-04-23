package Estudo36;

public class Main {
    public static void main(String[] args) {

        Cliente cliente = new Cliente("Paulo Luan Oliveira Cavalcanti", "admin");

        LoginSystem login = new LoginSystem(cliente);

        String tentativa = "ADMIN";

        System.out.println("NOME DO CLIENTE: " + cliente.nomeCompleto);
        System.out.println("PRIMEIRO NOME: " + cliente.getPrimeiroNome());
        System.out.println("STATUS DO LOGIN: " + login.ValidarLogin(tentativa));
    }
}
