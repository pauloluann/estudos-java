package Estudo45;

public class Main {
    public static void main(String[] args) {

        Cliente cliente = new Cliente("PAULO LUAN OLIVEIRA CAVALCANTI", "VIP");
        Quarto quarto = new Quarto(77, "LUXO", 250);
        Reserva reserva = new Reserva(cliente, quarto, 10);

        Hotel hotel = new Hotel(reserva);

        hotel.exibirResumo();

    }
}
