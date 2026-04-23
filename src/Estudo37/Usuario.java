package Estudo37;

public class Usuario {
    String nomeComeplto;
    String senha;

    Usuario(String nomeComeplto, String senha) {
        this.nomeComeplto = nomeComeplto;
        this.senha = senha;
    }
    public String getNomeComeplto() {
        return nomeComeplto.toUpperCase();
    }
    public String getPrimeiroNome() {
        String[] PrimeiroNome = nomeComeplto.split(" ");
        return PrimeiroNome[0];

    }
    public String getSenha() {
        return senha;
    }

}
