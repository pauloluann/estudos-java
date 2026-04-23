package Estudo42;

public class Main {
    public static void main(String[] args) {

        Cliente cliente = new Cliente("PAULO LUAN OLIVEIRA CALVALCANTI", "VIP");
        Prato prato = new Prato("LASANHA", "COMIDA", 27.99);

        Conta conta = new Conta(cliente, prato);

        conta.exibirResumo();

        }

    }

