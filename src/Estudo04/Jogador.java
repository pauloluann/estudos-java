package Estudo04;

public class Jogador {
    String nome;
    public int pontos;
    public int nivel;

    public void vereficarpontos() {
        if (this.pontos >= 9000) {
            System.out.println(this.nome + " - " + "Top jogador" + " - " + this.pontos);
        } else if (this.pontos >= 7000 && this.pontos < 9000) {
            System.out.println(this.nome + " - " + "Jogador Bom" + " - " + this.pontos);
        } else {
            System.out.println(this.nome + " - " + "Jogador Ruim" + " - " + this.pontos);
        }

    }
    public void verificarnivel() {
        if (this.nivel >= 900) {
            System.out.println(this.nome + " - " + "Nivel: Pro");
        } else if (this.nivel >=7000 && this.nivel < 9000) {
            System.out.println(this.nome + " - " + "Nivel: Medio");
        } else {
            System.out.println(this.nome + " - " + "Nivel: iniciante");
        }
    }
}
