package Estudo47;

public class Cliente {
    String nomeCompleto;
    String tipo;
    int idade;

    Cliente(String nomeCompleto, int idade, String tipo) {
        this.nomeCompleto = nomeCompleto;
        this.idade = idade;
        this.tipo = tipo;
    }
    public String getNomeCompleto() {
        return nomeCompleto.toUpperCase();
    }
    public String getPrimeiroNome() {
        String[] PrimeiroNome = nomeCompleto.split(" ");
        return PrimeiroNome[0].toUpperCase();
    }
    public int getIdade() {
        return idade;
    }
    public String getTipo() {
        return tipo;
    }

}
