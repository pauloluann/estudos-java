package Estudo15;

public class Main {
    public static void main(String[] args) {

        Marca marca1 = new Marca("chevrolet", " EUA", 1911);
        Modelo modelo1 = new Modelo("Astra", "Prata", 2011, 45000.00, marca1);
        Pessoa pessoa1 = new Pessoa("Paulo", "namorando", 22, 3000.00, 4000.00, 2000.00, modelo1);

        Marca marca2 = new Marca("Volkswagen", "Alemanha", 1950);
        Modelo modelo2 = new Modelo("Jetta", "Prata", 2017, 45000.00, marca2);
        Pessoa pessoa2 = new Pessoa("Luan", "Solteiro", 25, 5000.00, 6000.00, 8000.00, modelo2);


       System.out.println("==================================");
       pessoa1.exibirtudo();
        System.out.println("==================================");
       pessoa2.exibirtudo();
        System.out.println("==================================");

    }

}
