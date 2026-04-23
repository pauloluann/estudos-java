package Estudo06;

public class Pessoa {
    public String nome;
    public int idade;
    public String cpf;

        public Pessoa (String nome, int idade, String cpf) {


            this.nome = nome;
            this.idade = idade;
            this.cpf = cpf;

        }

        public void exibirinformacoes() {
            System.out.println("Nome: " + this.nome);
            System.out.println("Idade: " + this.idade);
            System.out.println("CPF: " + this.cpf);


        }

    }
