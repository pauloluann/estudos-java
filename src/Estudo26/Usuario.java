package Estudo26;

public class Usuario {
    String nomeCompleto;
    String login;

    Usuario(String nomeCompleto, String login) {
        this.nomeCompleto = nomeCompleto;
        this.login = login;

    }

    public String getPrimeiroNome() {
        String[] primeironome = nomeCompleto.split(" ");
        return primeironome[0];

    }
    public String getLogin() {
       return login;
    }

}
