package Estudo41;

public class Cliente {
    String nomeCompleto;
    String tipo;

    Cliente(String nomeCompleto, String tipo) {
        this.nomeCompleto = nomeCompleto;
        this.tipo = tipo;
    }
    public String getNomeCompleto() {
        return nomeCompleto;
    }
    public String getPrimiroNome() {
        String[] PrmeiroNome = nomeCompleto.split(" ");
        return PrmeiroNome[0];
    }
    public String getTipo() {
        return tipo;
    }
}
