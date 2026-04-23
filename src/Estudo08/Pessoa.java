package Estudo08;

public class Pessoa {
    public String nome;
    public int ano;
    public String data;

    Pessoa(String nome, int ano, String data) {
        this.nome = nome;
        this.ano = ano;
        this.data = data;

    }

    public void exibirinformacoes() {
        System.out.println("Nome: " + this.nome);
        System.out.println("Ano de Nascimento: " + this.ano);
        System.out.println("Data de Nascimento: " + this.data);
    }
}
