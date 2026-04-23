package Estudo14;

public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("Paulo", 22, 5,5,6);
        Turma turma1 = new Turma("ADS 1 PERIODO", aluno1);
        Aluno aluno2 = new Aluno("Luan", 30, 7,8,9);
        Turma turma2 = new Turma("ADS 2 PERIODO", aluno2);

        aluno1.getSituaçao();
        System.out.println("========== TABELA DOS ALUNOS ============");
        System.out.println("Nome: " + aluno1.getnomealuno());
        System.out.println("Nome: " + aluno1.getidade());
        System.out.println("Situaçao: " + turma1.getSituaçao());
        System.out.println("Media: " + turma1.calcularMedia());

        System.out.println("=======================================");

        aluno2.getSituaçao();
        System.out.println("Nome: " + aluno2.getnomealuno());
        System.out.println("Nome: " + aluno2.getidade());
        System.out.println("Situaçao: " + turma2.getSituaçao());
        System.out.println("Media: " + turma2.calcularMedia());


    }
}
