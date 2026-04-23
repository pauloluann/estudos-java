package Estudo05;

public class Main {
     public static void main(String[] args) {

         Pessoa pessoa1 = new Pessoa();
         pessoa1.nome = "Paulo";
         pessoa1.idade = 22;
         pessoa1.cpf = "117.052.534-23";

         Pessoa pessoa2 = new Pessoa();
         pessoa2.nome = "Gisele";
         pessoa2.idade =  17;
         pessoa2.cpf = "000.000.000-00";

         pessoa1.exibirInformacoes();
         System.out.println("-----------------------------------");
         pessoa2.exibirInformacoes();
         }
    }