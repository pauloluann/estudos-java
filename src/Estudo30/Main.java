package Estudo30;

public class Main {
    public static void main(String[] args) {

        Pessoa p = new Pessoa("Paulo", 15);

        if(p.getIdade() > 18) {
            System.out.println("Maior de idade");
        } else {
            System.out.println("Menor de idade");
        }

    }
}
