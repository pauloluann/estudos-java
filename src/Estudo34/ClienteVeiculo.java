package Estudo34;

import Estudo33.Cliente;

public class ClienteVeiculo {
    String nomeProprietario;
    String modeloVeiculo;

    ClienteVeiculo(String nomeProprietario, String modeloVeiculo) {
        this.nomeProprietario = nomeProprietario;
        this.modeloVeiculo = modeloVeiculo;
    }
    public String getNomeProprietario() {
        String[] primeiroNome = nomeProprietario.split(" ");
        return primeiroNome[0];
    }
    public String getPrimeiroNome() {
        return nomeProprietario;
    }
    public String getModeloVeiculo() {
        return modeloVeiculo.toUpperCase();

    }
}
