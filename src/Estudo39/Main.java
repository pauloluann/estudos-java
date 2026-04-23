package Estudo39;

public class Main {
    public static void main(String[] args) {


        Personagem p1 = new Personagem("Paulo", 100, 20);
        Personagem p2 = new Personagem("Luan", 100, 25);

        Batalha batalha = new Batalha(p1, p2);

        batalha.iniciarBatalha();
        batalha.exibirVencedor();
    }

}
