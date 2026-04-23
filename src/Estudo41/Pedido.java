package Estudo41;

public class Pedido {
    Cliente cliente;
    Produto produto;

    Pedido(Cliente cliente, Produto produto) {
        this.cliente = cliente;
        this.produto = produto;
    }
    public double verificarDesconto() {
        if(cliente.getTipo().equalsIgnoreCase("Vip")) {
            return 0.10;
        } else {
            return 0;
        }
    }
    public String verificarCategoria() {
        if(produto.getCategoria().equalsIgnoreCase("Alimento")) {
            return ("Produto perecível");
        } else {
            return ("Produto comum");
        }
    }
    public double calcularPrecoFinal() {
        double preco = produto.getPreco();
        double desconto = preco * verificarDesconto();
        return preco - desconto;
        }
    }

