package Estudo09;

public class Main {
    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa();
        Pessoa pessoa2 = new Pessoa();


        pessoa1.nome = "Paulo";
        pessoa1.idade = 22;
        pessoa1.ano = "30/03/2026";
        pessoa1.salario = 4500.00;

        pessoa2.nome = "Luan";
        pessoa2.idade = 27;
        pessoa2.ano = "30/03/2030";
        pessoa2.salario = 12000.00;

        System.out.println("-------------TABELA DA VIDA DE PAULO LUAN---------------");
        System.out.println("Nome: " + pessoa1.nome);
        System.out.println("idade: " + pessoa1.idade);
        System.out.println("Ano presente: " + pessoa1.ano);
        System.out.println("Salario atual: " + pessoa1.salario);
        System.out.println("---------------------------------------------------------");
        System.out.println("Nome: " + pessoa2.nome);
        System.out.println("idade: " + pessoa2.idade);
        System.out.println("Ano futuro: " + pessoa2.ano);
        System.out.println("Salario futuro: " + pessoa2.salario);
        System.out.println("---------------------------------------------------------");


        Modelo modelo1 = new Modelo();

        modelo1.nome = "Astra 2011";
        modelo1.ano = 2003;
        modelo1.preço = 40000.00;

        Modelo modelo2 = new Modelo();

        modelo2.nome = "Jetta 211";
        modelo2.ano = 2014;
        modelo2.preço = 80000.00;

        pessoa1.carro = modelo1;
        pessoa2.carro = modelo2;
        pessoa1.exibir();
        System.out.println("---------------------------------------------------------");
        pessoa2.exibir();
        System.out.println("-------------PAULO LUAN VENCEU NA VIDA---------------");
    }
}


