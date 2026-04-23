package Estudo24;

public class Participante {
    String nomeCompleto;
    String situaçao;
    int idade;

    Participante (String nomeCompleto, String situaçao, int idade) {
        this.nomeCompleto = nomeCompleto;
        this.situaçao = situaçao;
        this.idade = idade;
    }
    public String getPrimeiroNome() {
        String[] PrimeiroNome = nomeCompleto.split(" ");
        return PrimeiroNome[0];
    }
    public String getSituaçao() {
        return situaçao;
    }
    public int getIdade() {
        return idade;
    }
}

