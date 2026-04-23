package Estudo14;

public class Turma {
    String nometurma;
    Aluno aluno;

    Turma(String nometurma, Aluno aluno) {
        this.nometurma = nometurma;
        this.aluno = aluno;
    }

    public double calcularMedia() {
        return aluno.calcularMedia();
    }
    public String getSituaçao() {
        return aluno.getSituaçao();
    }


}
