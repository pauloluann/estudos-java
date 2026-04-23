package Estudo01;

public class Main {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa();

        pessoa.nome = "Paulo";
        pessoa.idade = 23;

        System.out.println("nome: " + pessoa.nome);
        System.out.println("idade: " + pessoa.idade);
    }
}