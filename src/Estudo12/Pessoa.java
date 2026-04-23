package Estudo12;

public class Pessoa {
    String nome;
    int idade;
    String informacao;
    double salario;

    Pessoa (String nome, int idade, String informacao, double salario) {
        this.nome = nome;
        this.idade = idade;
        this.informacao = informacao;
        this.salario = salario;


    }

    public void exibirdados() {
        System.out.println("Nome do Personagem: " + this.nome);
        System.out.println("Idade: " + this.idade);
        System.out.println("Informaçoes: " + this.informacao);
        System.out.println("Salario: " + this.salario);


    }
}
