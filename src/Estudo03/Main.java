package Estudo03;
public class Main {
    public static void main(String[] args) {
            Pessoa pessoa1 = new Pessoa();
            Pessoa pessoa2 = new Pessoa();
            Aluno aluno1 = new Aluno();
            Aluno aluno2 = new Aluno();

            pessoa1.nome = "Luan";
            pessoa1.idade = 22;

            pessoa2.nome = "Gisa";
            pessoa2.idade = 17;

            pessoa1.verificarIdade();
            pessoa2.verificarIdade();
            System.out.println("-----------------------------");
            pessoa1.classificaridade();
            pessoa2.classificaridade();
            System.out.println("------------------------------");

            aluno1.nome = "Paulinho";
            aluno1.nota = 6;
            aluno2.nome = "Gisinha";
            aluno2.nota =  9;

            aluno1.verificaraprovacao();
            aluno2.verificaraprovacao();
        }
    }