package Estudo49;

public class Oficina {
    OrdemServico ordemServico;

    Oficina(OrdemServico ordemServico) {
        this.ordemServico = ordemServico;
    }
    public double calcularSubtotal() {
        double preco = ordemServico.getServico().getPreco();
        double quantidade = ordemServico.getQuantidade();
        return preco * quantidade;
    }
    public double calcularTaxa() {
        double subtotal = calcularSubtotal();
        if(ordemServico.getServico().getCategoria().equalsIgnoreCase("motor")) {
            return subtotal * 0.20;
        } else {
            return subtotal * 0.10;
        }
    }
    public double calcularDesconto() {
        double subtotal = calcularSubtotal();
        if(ordemServico.getCliente().getTipo().equalsIgnoreCase("vip")) {
            return subtotal * 0.15;
        } else {
            return 0;
        }
    }
    public double calcularTotal() {
        return calcularSubtotal() + calcularTaxa() - calcularDesconto();
    }
    public String mensagemFinal() {
        if(ordemServico.getCliente().getTipo().equalsIgnoreCase("vip") && ordemServico.getServico().getCategoria().equalsIgnoreCase("motor")) {
            return ("SERVIÇO PREMIUM");
        } else if(ordemServico.getCliente().getTipo().equalsIgnoreCase("VIP")) {
            return ("CLIENTE VIP");
        } else {
            return ("CLIENTE PADRAO");
        }
    }

}
