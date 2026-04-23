package Estudo34;

public class Main {
    public static void main(String[] args) {

        itemServico[] itemServico = new itemServico[3];


        ClienteVeiculo cliente = new ClienteVeiculo("Paulo Luan Oliveira Cavalcanti", "Astra 2011");

        itemServico item1 = new itemServico("Oleo", 99.00, 2);
        itemServico item2 = new itemServico("Filtro de combustivel", 170.00, 1);
        itemServico item3 = new itemServico("Coletor 4x1", 245.00, 1);


        FaturaOficina fatura = new FaturaOficina(cliente, item1, item2, item3);

        fatura.exibirResumo();
    }
}
