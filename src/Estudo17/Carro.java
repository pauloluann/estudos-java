package Estudo17;

public class Carro {
    String nome;
    int ano;
    boolean disponivel;

    public Carro(String nome, int ano) {

        this.nome = nome;
        this.ano = ano;
        this.disponivel = true;

    }

    public String getNome() {
        return nome;
    }

    public int getAno() {
        return ano;
    }

}
