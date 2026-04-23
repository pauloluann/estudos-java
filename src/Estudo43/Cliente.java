package Estudo43;

public class Cliente {
    String nomeCompleto;
    String cidade;
    String tipo;

    Cliente(String nomeCompleto, String cidade, String tipo) {
        this.nomeCompleto = nomeCompleto;
        this.cidade = cidade;
        this.tipo = tipo;
    }
    public String getNomeCompleto() {
        return nomeCompleto;
    }
    public String getPrimeiroNome() {
        String[] PrimeiroNome = nomeCompleto.split(" ");
        return PrimeiroNome[0];
    }
    public String getCidade() {
        return cidade;
    }
    public String getTipo() {
        return tipo;
    }

}
