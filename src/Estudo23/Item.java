package Estudo23;

public class Item {
    String nome;
    double preco;
    boolean disponivel;

    Item(String nome, double preco, boolean disponivel) {
         this.nome = nome;
         this.preco = preco;
         this.disponivel = disponivel;
    }
    public String getNome() {
        return nome;

    }
    public double getPreco() {
        return preco;
    }
    public boolean getDisponivel() {
        return disponivel;
    }

}
