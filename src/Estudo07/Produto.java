package Estudo07;

public class Produto {
    public String nome;
    public double preço;
    public String quantidade;

       public Produto(String nome, double preço, String quantidade) {
           this.nome = nome;
           this.preço = preço;
           this.quantidade = quantidade;

       }

       public void exibirinformacoes() {
           System.out.println("Produto: " + this.nome);
           System.out.println("Preço: " + this.preço);
           System.out.println("Quantidade: " + this.quantidade);

       }
}
