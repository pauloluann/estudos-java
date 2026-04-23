package Estudo28;

public class Main {
    public static void main(String[] args) {


    Pessoa pessoa = new Pessoa("Paulo Luan");

    if (pessoa.getNome().toUpperCase().charAt(0) == 'P') {
        System.out.println("Nome Especial");
    } else {
        System.out.println("Nome Comum");
    }

    }
}
