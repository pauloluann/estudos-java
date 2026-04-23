package Estudo13;

public class Main {
    public static void main(String[] args) {

        Aluno aluno = new Aluno("Paulo", "2244", 4, 3, 8);

       aluno.getSituaçao();
       System.out.println("Media: " + aluno.calcularMedia());
       System.out.println("Situaçao: " + aluno.getSituaçao());

    }
}
