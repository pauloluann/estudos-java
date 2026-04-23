package Estudo11;

public class Pessoa {
    public String nome;
    public int idade;
    public double salario;

    public void exibirinformacoes() {
        System.out.println("Nome: " + this.nome);
        System.out.println("Idade: " + this.idade);
        System.out.println("Salario mensal: " + this.salario);
    }
}

