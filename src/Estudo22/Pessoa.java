package Estudo22;

public class Pessoa {
    String nome;
    int idade;
    String sexo;

    Pessoa(String nome, int idade, String sexo) {
        this.nome = nome;
        this.idade = idade;
        this.sexo = sexo;

    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;

    }

    public String getSexo() {
        return sexo;

    }
    public void exibirifor() {
        System.out.println("Nome: " + getNome().toUpperCase());
        System.out.println("Idade: " + getIdade());
        System.out.println("Sexo: " + getSexo().toUpperCase());
    }

}
