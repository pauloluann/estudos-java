package Estudo45;

public class Reserva {
    Cliente cliente;
    Quarto quarto;
    int quantidadeDias;

    Reserva(Cliente cliente,Quarto quarto, int quantidadeDias) {
        this.cliente = cliente;
        this.quarto = quarto;
        this.quantidadeDias = quantidadeDias;
    }
}
