package Estudo39;

public class Batalha {
    Personagem personagem1;
    Personagem personagem2;
    int rodada;

    Batalha(Personagem personagem1, Personagem personagem2) {
        this.rodada = 1;
        this.personagem1 = personagem1;
        this.personagem2 = personagem2;

    }

    public void iniciarBatalha() {
        rodada = 1;

        while (personagem1.estaVivo() && personagem2.estaVivo()) {
            System.out.println("===== RODADA " + rodada + " =====");

            personagem2.receberDano(personagem1.ataque);
            System.out.println(personagem1.nome + " atacou " + personagem2.nome + " causando " + personagem1.ataque + " de dano. A vida de " + personagem2.nome + ": " + personagem2.vida);

            if (personagem2.estaVivo()) {
                personagem1.receberDano(personagem2.ataque);
                System.out.println(personagem2.nome + " atacou " + personagem1.nome + " causando " + personagem2.ataque + " de dano. A vida de " + personagem1.nome + ": " + personagem1.vida);

            }
            rodada++;
        }
    }

    public void exibirVencedor() {
        if (personagem1.estaVivo() && !personagem2.estaVivo()) {
            System.out.println("VENCEDOR: " + personagem1.nome);
        } else if (!personagem1.estaVivo() && personagem2.estaVivo()) {
            System.out.println("VENCEDOR: " + personagem2.nome);
        } else {
            System.out.println("EMPATE!!");
        }

    }
}



