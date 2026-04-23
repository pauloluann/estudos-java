package Estudo36;

public class Cliente {
    String nomeCompleto;
    String login;

    Cliente(String nomeCompleto, String login) {
        this.nomeCompleto = nomeCompleto;
        this.login = login;

    }
    public String getPrimeiroNome() {
        String[] primeiroNome = nomeCompleto.split(" ");
        return primeiroNome[0];
    }
    public String getnomeCompleto() {
        return nomeCompleto.toUpperCase();
    }
    public String getLogin() {
        return login;
    }
}
