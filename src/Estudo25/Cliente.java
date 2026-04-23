package Estudo25;

public class Cliente {
    String nomeCompleto;
    int mesa;

    Cliente(String nomeCompleto, int mesa) {
        this.nomeCompleto = nomeCompleto;
        this.mesa = mesa;

    }

    public String getPrimeiroNome() {
        String[] primeironome = nomeCompleto.split(" ");
        return primeironome[0];
    }

    public int getMesa() {
        return mesa;
    }
    public String nomeMIUSCULO() {
        return nomeCompleto.toUpperCase();
    }

}
