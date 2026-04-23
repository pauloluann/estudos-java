package Estudo39;

public class Personagem {
    String nome;
    int vida;
    int ataque;

    Personagem(String nome, int vida, int ataque) {
        this.nome = nome;
        this.vida = vida;
        this.ataque = ataque;

    }
    public boolean estaVivo() {
        if (vida > 0) {
            return true;
        } else {
            return false;
        }
    }
    public int receberDano(int dano) {
        vida = vida - dano;
        if(vida < 0) {
            vida = 0;
        }
        return vida;



    }

}
