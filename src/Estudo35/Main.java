package Estudo35;

public class Main {
    public static void main(String[] args) {

       Aluno[] alunos = new Aluno[3];

       alunos[0] = new Aluno("Paulo", 6,7,9);
       alunos[1] = new Aluno("Luan",8,9,5);
       alunos[2] = new Aluno("Gisele",6,6,3);

       for(int i = 0; i < alunos.length; i++) {
           System.out.println((i + 1) + " - " + alunos[i].getNome() + " - Media: " + alunos[i].calcularMedia() + " - " + alunos[i].situaçao());

       }

    }
}
