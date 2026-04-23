package Estudo45;

public class Quarto {
    int numero;
    String tipo;
    double precoDiaria;

    Quarto(int numero, String tipo, double precoDiaria) {
        this.numero = numero;
        this.tipo = tipo;
        this.precoDiaria = precoDiaria;
    }
    public int getNumero() {
        return numero;
    }
    public String getTipo() {
        return tipo;
    }
    public double getPrecoDiaria() {
        return precoDiaria;
    }

}
