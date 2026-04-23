package Estudo18;

public class Pedido {
    String item;
    boolean disponivel;


    Pedido (String item, boolean disponivel) {
        this.item = item;
        this.disponivel = disponivel;
    }

    public String getItem() {
        return item;
    }

    public boolean getDisponivel() {
      return disponivel;
    }
}
