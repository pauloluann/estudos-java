package Estudo38;

public class Main {
    public static void main(String[] args) {

        Produto produto = new Produto("PC GAMER", "ELETRONICO");

        VerificarProduto categoria = new VerificarProduto(produto);

        String tentativa = "ELETRONICO";

        System.out.println("NOME DO PRODUTO: " + produto.getNome());
        System.out.println("VERIFICAÇAO: " + categoria.verificarCategoria(tentativa));


    }
}
