package Estudo18;

public class Main {
    public static void main(String[] args) {


        Cliente cliente = new Cliente("Paulo");
        Pedido pedido = new Pedido("Hamburger", false);

        String escolha = "Hamburger";
        boolean disponivel = true;

        if(pedido.item.equalsIgnoreCase(escolha) && pedido.disponivel) {
            System.out.println("Pedido realizado!");
        } else if(!pedido.item.equalsIgnoreCase(escolha)) {
            System.out.println("Pedido nao encontrado!");
        } else {
            System.out.println("Item indisponivel!");

        }


    }
}
