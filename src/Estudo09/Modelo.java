package Estudo09;

public class Modelo {
    public String nome;
    public int ano;
    public double preço;

    public void exibirmodelo() {
        System.out.println("Modelo: " + this.nome);
        System.out.println("Ano do veiculo: " + this.ano);
        System.out.println("Preço do veiculo: " + this.preço);

    }
}
