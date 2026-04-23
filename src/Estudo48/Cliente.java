package Estudo48;

public class Cliente {
    String nome;
    String tipo;

    Cliente(String nome, String tipo) {
        this.nome = nome;
        this.tipo = tipo;
    }
    public String getNome() {
        return nome.toUpperCase();
    }
    public String getTipo() {
        return tipo;
    }
    public String getPrimeiroNome() {
        String[] PrimeiroNome = nome.split(" ");
        return PrimeiroNome[0].toUpperCase();
    }
}
