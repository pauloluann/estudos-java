package Estudo33;

public class Compra {
    Cliente cliente;
    Produto produto;

    Compra(Cliente cliente, Produto produto) {
        this.cliente = cliente;
        this.produto = produto;
    }

    public void verificarCliente() {
        if (cliente.getTipo().equalsIgnoreCase("vip")) {
            System.out.println("Cliente vip");
        } else {
            System.out.println("Cliente normal");
        }
    }
    public double calcularDescontoTotal() {
        return produto.calcularDesconto(cliente);
    }
    public double calcularPreçoFinal() {
        return produto.getPreço() - calcularDescontoTotal();
    }

    public void exibirResumo() {
          System.out.println("Cliente: " + cliente.getNome());
          System.out.println("Tipo: " + cliente.getTipo());

          System.out.println("Produto: " + produto.getNome());
          System.out.println("Preço: R$ " + produto.getPreço());

          double desconto = calcularDescontoTotal();
          System.out.println("Desconto: " + desconto);
          System.out.println("Preço final: " + calcularPreçoFinal());


    }
}

