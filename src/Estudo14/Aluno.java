package Estudo14;

public class Aluno {
    String nome;
    int idade;
    double nota1, nota2, nota3;

    Aluno(String nome, int idade, double nota1, double nota2, double nota3) {

        this.nome = nome;
        this.idade = idade;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }
    public String getnomealuno() {
        return  nome;

    }

    public double calcularMedia() {
        return (nota1 + nota2 + nota3) / 3;
    }

    public String getSituaçao() {
        double media = calcularMedia();

        if (media >= 7) {
            return ("Aprovado");
        } else if (media >= 5) {
            return ("Recuperaçao");
        } else
            return ("Reprovado");

    }
    public int getidade() {
        return idade;
    }
}
