package Estudo26;

public class Main {
    public static void main(String[] args) {

        Usuario usuario = new Usuario("Paulo Luan", "Admin");
        String tentatica = "ADMIN";


        if (usuario.getLogin().equalsIgnoreCase(tentatica)) {
            System.out.println("Acesso permito");
        } else {
            System.out.println("Acesso negado");
        }

    }
}
