package Estudo17;

public class Main {
    public static void main(String[] args) {

        Pessoa pessoa = new Pessoa("Paulo", 18);
        Carro carro = new Carro("Civic", 1999);

        carro.disponivel = false;
        String escolha = "CIVIC";

        if (!carro.getNome().equalsIgnoreCase(escolha)) {
            System.out.println("Carro nao encontrado");
        } else if (!carro.disponivel) {
            System.out.println("Carro ja esta alugado");
        } else if (pessoa.getIdade() < 18)  {
            System.out.println("Menor de idade nao pode alugar");
        } else {
            System.out.println(pessoa.getNome() + " - " + "alugou o carro");
        }

    }
}