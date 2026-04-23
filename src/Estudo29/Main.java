package Estudo29;

public class Main {
    public static void main(String[] args) {

        Usuario usuario = new Usuario("Paulo Luan", "Loro12Boi");

        String tentativa = "LORO12BOI";

        if (usuario.getSenha().equalsIgnoreCase(tentativa)) {
            System.out.println("Login Realizado");
        } else {
            System.out.println("Login nao realizado");
        }
    }
}
