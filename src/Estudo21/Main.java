package Estudo21;

public class Main {
    public static void main(String[] args) {
        String[] logins = {"Admin", "user", "Paulo"};

        String tentativa = "Paulo";
        boolean encontrou = false;

        for (int i = 0; i < logins.length; i++) {

            if (logins[i].equalsIgnoreCase(tentativa)) {
                encontrou = true;
                break;
            }
        }
        if (encontrou) {
            System.out.println("Acesso Permitido");
        } else {
            System.out.println("Acesso Negado");
        }

    }

}


