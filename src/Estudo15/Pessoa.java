package Estudo15;

public class Pessoa {
    String nome;
    String status;
    int idade;
    double salario1;
    double salario2;
    double salario3;

    Modelo modelo;

    Pessoa(String nome, String status, int idade, double salario1, double salario2, double salario3, Modelo modelo) {

        this.nome = nome;
        this.status = status;
        this.idade = idade;
        this.salario1 = salario1;
        this.salario2 = salario2;
        this.salario3 = salario3;
        this.modelo = modelo;


    }

    public String getinformaçoes() {
        return nome;
    }

    public int getidade() {
        return idade;
    }

    public String getStatus() {
        return status;
    }

    public double getSalario() {
        return (salario1 + salario2 + salario3);
    }

    public String getsituaçaofinal() {
        double salariofinal = getSalario();

        if (salariofinal >= 10000.00) {
            return ("Salario Bom");
        } else if (salariofinal >= 5000.00) {
            return ("Salario Medio");
        } else {
            return ("Salario Baixo");

        }
    }
        public void exibirtudo() {
            System.out.println("Nome: " + this.getinformaçoes());
            System.out.println("Idade: " + this.getidade());
            System.out.println("Status: " + this.getStatus());
            System.out.println("Salario Medio: " + this.getSalario());
            System.out.println("Situaçao: " + this.getsituaçaofinal());
            System.out.println("Modelo do Carro: " + this.modelo.nomecarro);
            System.out.println("Marca: " + this.modelo.marca.nome);
        }
    }




