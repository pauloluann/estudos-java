package Estudo49;

public class OrdemServico {
    Cliente cliente;
    Servico servico;
    int quantidade;

    OrdemServico(Cliente cliente, Servico servico, int quantidade) {
        this.cliente = cliente;
        this.servico = servico;
        this.quantidade = quantidade;

    }
    public Cliente getCliente() {
        return cliente;
    }
    public Servico getServico() {
        return servico;
    }
    public int getQuantidade() {
        return quantidade;
    }

}
