package Estudo34;

import Estudo33.Cliente;

public class FaturaOficina {
    ClienteVeiculo cliente;
    itemServico item1;
    itemServico item2;
    itemServico item3;


    FaturaOficina(ClienteVeiculo cliente, itemServico item1, itemServico item2, itemServico item3) {
        this.cliente = cliente;
        this.item1 = item1;
        this.item2 = item2;
        this.item3 = item3;
    }

    public double calcularMaoDeObra() {
        double taxa = calcularSubtotal();
        if (taxa >= 300) {
            return taxa * 0.10;
        } else {
            return taxa * 0.15;
        }
    }

    public double calcularDesconto() {
        String nome = cliente.getNomeProprietario().toUpperCase();
        if (nome.endsWith("O")) {
            return 25;
        } else {
            return 0;
        }
    }

    public double calcularValorFinal() {
        return calcularSubtotal() + calcularMaoDeObra() - calcularDesconto();

    }

    public double calcularSubtotal() {
        itemServico[] itens = {item1, item2, item3};

        double subtotal = 0;

        for(int i = 0; i < itens.length; i++) {
            subtotal += itens[i].calcularTotalItem();

        }
        return subtotal;

    }
    public void exibirResumo() {

        System.out.println("======== FATURA DA OFICINA ========\n");

        System.out.println("Proprietário: " + cliente.getNomeProprietario());
        System.out.println("Primeiro nome: " + cliente.getPrimeiroNome());
        System.out.println("Veículo: " + cliente.getModeloVeiculo());

        System.out.println("\nServiços Realizados:");

        itemServico[] itens = {item1, item2, item3};

        for (int i = 0; i < itens.length; i++) {
            System.out.println((i + 1) + " - "
                    + itens[i].getDescriçaoPeca()
                    + " | Qtd: " + itens[i].quantidade
                    + " | Total: R$ " + String.format("%.2f", itens[i].calcularTotalItem()));
        }

        System.out.println("\nSubtotal: R$ " + String.format("%.2f", calcularSubtotal()));
        System.out.println("Mão de Obra: R$ " + String.format("%.2f", calcularMaoDeObra()));
        System.out.println("Desconto (Promoção): R$ " + String.format("%.2f", calcularDesconto()));
        System.out.println("Valor final: R$ " + String.format("%.2f", calcularValorFinal()));
    }

}






