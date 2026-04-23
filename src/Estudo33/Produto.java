package Estudo33;

public class Produto {
    String nome;
    double preço;
    String categoria;

    Produto(String nome, double preço, String categoria ) {
        this.nome = nome;
        this.preço = preço;
        this.categoria = categoria;
    }
    public String getNome() {
        return nome;
    }
    public double getPreço() {
        return preço;
    }
    public double calcularDesconto(Cliente cliente) {
        double desconto = 0;
        if(categoria.equalsIgnoreCase("Alimento")) {
            desconto = preço * 0.10;
        }
        if(cliente.getTipo().equalsIgnoreCase("vip")) {
            desconto += preço * 0.05;
        }
        return desconto;

        }
    }

