package Estudo38;

public class VerificarProduto {
    Produto produto;

    VerificarProduto(Produto produto) {
        this.produto = produto;
    }

    public String verificarCategoria(String categoriaDigitada) {
        if (produto.getCategoria().equalsIgnoreCase(categoriaDigitada)) {
            return ("Produto perecivel");
        } else {
            return ("Produto comum");


        }
    }
}