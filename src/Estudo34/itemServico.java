package Estudo34;

public class itemServico {
    String descriçaoPeca;
    double valorUnitario;
    int quantidade;

    itemServico(String descriçaoPeca, double valorUnitario, int quantidade) {
        this.descriçaoPeca = descriçaoPeca;
        this.valorUnitario = valorUnitario;
        this.quantidade = quantidade;
    }
    public String getDescriçaoPeca() {
        return descriçaoPeca;
    }
    public double getValorUnitario() {
        return valorUnitario;

    }
    public int getQuantidade() {
        return quantidade;
    }
    public double calcularTotalItem() {
        return valorUnitario * quantidade;

    }

}
