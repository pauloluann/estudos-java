package Estudo15;

public class Modelo {
    String nomecarro;
    String cor;
    int anocarro;
    double preçocarro;
    Marca marca;



    Modelo(String nomecarro, String cor, int anocaro, double preçocarro, Marca marca) {

        this.nomecarro = nomecarro;
        this.cor = cor;
        this.anocarro = anocarro;
        this.preçocarro = preçocarro;
        this.marca = marca;
    }
    public String getnomecarro() {
        return nomecarro;
    }
    public String getcor() {
        return cor;
    }

    public int getanocarro() {
        return anocarro;
    }

    public double getpreçocarro() {
        return preçocarro;
    }

    }

