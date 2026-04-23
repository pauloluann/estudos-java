package Estudo44;

public class Main {
    public static void main(String[] args) {

        Cliente cliente = new Cliente("PAULO LUAN OLIVEIRA CAVALCANTI", "VIP");
        Ingresso ingresso = new Ingresso("BATMAN", "2D", 15.00);
        Compra compra = new Compra(cliente, ingresso, 1);

        Cinema cinema = new Cinema(compra);

        cinema.exibirResumo();

    }
}
