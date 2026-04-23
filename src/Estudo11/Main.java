package Estudo11;

public class Main {
    public static void main(String[] args) {

        Pessoa pessoa1 = new Pessoa();
        Pessoa pessoa2 = new Pessoa();
        Pessoa pessoa3 = new Pessoa();

        pessoa1.nome = "Paulo";
        pessoa1.idade = 25;
        pessoa1.salario = 6500.00;

        pessoa2.nome = "Luan";
        pessoa2.idade = 32;
        pessoa2.salario = 3500.00;

        pessoa3.nome = "Oliveira";
        pessoa3.idade = 42;
        pessoa3.salario = 9500.00;

        pessoa1.exibirinformacoes();
        System.out.println("---------------------------------------");
        pessoa2.exibirinformacoes();
        System.out.println("---------------------------------------");
        pessoa3.exibirinformacoes();
        System.out.println("---------------------------------------");

        }
    }