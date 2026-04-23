package Estudo15;

public class Marca {
    String nome;
    String pais;
    int anofundaçao;

    Marca(String nome, String pais, int anofundaçao) {
        this.nome = nome;
        this.pais = pais;
        this.anofundaçao = anofundaçao;
    }

    public String getnome() {
        return nome;
    }
    public String getpais() {
        return pais;
    }
}