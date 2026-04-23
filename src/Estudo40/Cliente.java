package Estudo40;

import javax.print.DocFlavor;

public class Cliente {
    String nomeCompleto;
    String tipo;

    Cliente(String nomeCompleto, String tipo) {
        this.nomeCompleto = nomeCompleto;
        this.tipo = tipo;

    }
    public String getNomeCompleto() {
        return nomeCompleto.toUpperCase();
    }
    public String getPrimeiroNome() {
        String[] PrimeiroNome = nomeCompleto.split(" ");
        return PrimeiroNome[0].toUpperCase();
    }
    public String getTipo() {
        return tipo;
    }
}
