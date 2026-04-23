package Estudo04;
public class Main {
    public static void main (String[] args) {
        Jogador jogador1 = new Jogador();
        Jogador jogador2 = new Jogador();
        Jogador jogador3 = new Jogador();
        Jogador jogador4 = new Jogador();
        Jogador jogador5 = new Jogador();

        jogador1.nome = "Luan";
        jogador1.pontos = 10000;

        jogador2.nome = "Gisele";
        jogador2.pontos = 9000;

        jogador3.nome = "Devol";
        jogador3.pontos = 8000;

        jogador4.nome = "Gisinha";
        jogador4.pontos = 7000;

        jogador5.nome = "Misterioso";
        jogador5.pontos = 6000;
        System.out.println("----------------------------------------");
        jogador1.vereficarpontos();
        jogador2.vereficarpontos();
        jogador3.vereficarpontos();
        jogador4.vereficarpontos();
        jogador5.vereficarpontos();
        System.out.println("----------------------------------------");
        jogador1.verificarnivel();
        jogador2.verificarnivel();
        jogador3.verificarnivel();
        jogador4.verificarnivel();
        jogador5.verificarnivel();
        System.out.println("----------------------------------------");

    }
}
