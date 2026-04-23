package Estudo32;

public class Main {
    public static void main(String[] args) {

        Aluno aluno = new Aluno("Paulo Luan Oliveira Cavalcanti", 6, 7, 8, 74);

        System.out.println("================= RESUMO COMPLETO DO ALUNO ===================");
        System.out.println("NOME DO ALUNO: " + aluno.getPrimeiroNomeMaiusculo());
        System.out.println("MEDIA DO ALUNO: " + aluno.calcularMedia());
        System.out.println("SITUAÇAO DE APROVAÇAO: " + aluno.sitaçaoMedia());
        System.out.println("SITUAÇAO DE FALTAS: " + aluno.getverificarFrequencia());
        System.out.println("================= FIM DO RESUMO DO ALUNO ===================");


    }
}
