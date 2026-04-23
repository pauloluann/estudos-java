package Estudo19;

public class Main {
    public static void main(String[] args) {

        Login login = new Login("Admin");
        Usuario usuario = new Usuario("Paulo", login);

        String tentativa = "Login";


        if (usuario.login.getlogin().equalsIgnoreCase(tentativa)) {
            System.out.println("Login Realizado" + "," + " " + usuario.getNome());
        } else {
            System.out.println("Acesso Negado" + ","+ " " + usuario.getNome());;
        }

    }
}
