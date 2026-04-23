package Estudo48;

public class MensagemFinal {
    Cliente cliente;

    MensagemFinal(Cliente cliente) {
        this.cliente = cliente;
    }
    public String mensagemFinal() {
        if (cliente.getTipo().equalsIgnoreCase("VIP")) {
            return ("LIVRO ESPECIAL");
        } else {
            return ("LIVRO COMUM");
        }
    }
    public void exibirmensagemFinal() {
        System.out.println("MENSAGEM FINAL: " + mensagemFinal());
    }
}
