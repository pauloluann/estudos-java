package Estudo19;

public class Usuario {
    String nome;
    Login login;

    Usuario (String nome, Login login) {
        this.nome = nome;
        this.login = login;

    }
    public String getNome() {
        return nome;
    }

}
