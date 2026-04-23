package Estudo02;

public class Main {
    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa();
        Pessoa pessoa2 = new Pessoa();

        pessoa1.nome = "Paulo Luan Oliveira Cavalcanti";
        pessoa2.nome = "Gisele Ferreira Rolim";
        pessoa1.idade = 22;
        pessoa2.idade = 17;

        System.out.println("-----------------------------------------------------------");
        System.out.println("Nome completo: " + pessoa1.nome);
        System.out.println("idade: " + pessoa1.idade);
        System.out.println("Nome completo: " + pessoa2.nome);
        System.out.println("idade: " + pessoa2.idade);
        System.out.println("-----------------------------------------------------------");

        if (pessoa1.idade >= 18) {
            System.out.println(pessoa1.nome + " - " + "Maior de idade: " + pessoa1.idade);
        } else {
            System.out.println(pessoa1.nome + " - " + "Menor de idade: " + pessoa1.idade);
        }
        if (pessoa2.idade >= 18) {
            System.out.println(pessoa2.nome + " - " + "Maior de idade: " + pessoa2.idade);
        } else {
            System.out.println(pessoa2.nome + " - " + "Menor de idade: " + pessoa2.idade);
        }
            System.out.println("-----------------------------------------------------------");

        if (pessoa1.idade <= 12) {
            System.out.println(pessoa1.nome + " - " + "Criança: " + pessoa1.idade);
        } else if (pessoa1.idade > 12 && pessoa1.idade < 18) {
            System.out.println(pessoa1.nome + " - " + "Adolecente: " + pessoa1.idade);
        } else {
            System.out.println(pessoa1.nome + " - " + "Adulto: " + pessoa1.idade);
        }
        if (pessoa2.idade >= 18) {
        System.out.println(pessoa2.nome + " - " + "Criança: " + pessoa2.idade);
        } else if (pessoa2.idade > 12 && pessoa2.idade < 18) {
            System.out.println(pessoa2.nome + " - " + "Adolecente: " + pessoa2.idade);
        } else {
            System.out.println(pessoa2.nome + " - " + "Adulto: " + pessoa2.idade);
        }
        System.out.println("-----------------------------------------------------------");
    }

}