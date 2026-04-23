package Estudo31;

public class Aluno {
    String nome;
    double nota1;
    double nota2;
    double nota3;

    Aluno(String nome, double nota1, double nota2, double nota3) {
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }
    public String getNome() {
        return nome.toUpperCase();
    }
    public double calcularMedia() {
        return (nota1 + nota2 + nota3) / 3;
    }
    public String situaçao() {
        if (calcularMedia() > 7) {
            return ("APROVADO");
        } else {
            return ("REPROVADO");
        }
    }
}
