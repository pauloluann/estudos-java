package Estudo37;

public class Main {
    public static void main(String[] args) {

        Usuario usuario = new Usuario("Paulo Luan Oliveira Cavalcanti", "Sapo12Boi");

        SistemaAcesso senha = new SistemaAcesso(usuario);

        String tentativa = "Sapo12Boii";

        System.out.println("Nome de Usuario: " + usuario.getNomeComeplto());
        System.out.println("Primeiro nome de Usuario: " + usuario.getPrimeiroNome());

        System.out.println("SENHA: " + senha.ValidarSenha(tentativa));


    }
}