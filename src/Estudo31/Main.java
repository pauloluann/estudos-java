package Estudo31;

public class Main {
    public static void main(String[] args) {

        Aluno aluno = new Aluno("Paulinho", 7, 7, 8);

        System.out.println("======== RESUMO DO ALUNO ========");
        System.out.println("NOME DO ALUNO: " + aluno.getNome());
        System.out.println("MEDIA DO ALUNO: " + aluno.calcularMedia());
        System.out.println("SITUAÇAO DO ALUNO: " + aluno.situaçao());
        System.out.println("==================================");

    }
}
