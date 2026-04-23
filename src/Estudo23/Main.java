package Estudo23;

public class Main {
    public static void main(String[] args) {

        Cliente cliente = new Cliente("Paulo");
        Item item = new Item("Hamburger", 25.00, true);

        String escolha = "Hamburger";
        if(item.getNome().equalsIgnoreCase(escolha)) {
            System.out.println("Cliente: " + cliente.nome.toUpperCase());
            System.out.println("Pedido Realizado");
            item.disponivel = false;

        } else if (!item.getNome().equalsIgnoreCase(escolha) && item.getDisponivel()) {
            System.out.println("Cliente: " + cliente.nome.toUpperCase());
            System.out.println("Pedido nao encontrado");
        } else {
            System.out.println("Cliente: " + cliente.nome.toUpperCase());
            System.out.println("Item indisponivel");
        }
    }
}
