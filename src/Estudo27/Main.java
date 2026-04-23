package Estudo27;

public class Main {
    public static void main(String[] args) {

        Produto p = new Produto("MOUSE", 99.00, true);

        String escolha = "mouse";
        boolean disponivel = true;

        if(p.getNome().equalsIgnoreCase(escolha) && p.isDisponivel()) {
            System.out.println("Produto comprado");
        } else {
            System.out.println("Produto nao comprado");

        }

    }
}
