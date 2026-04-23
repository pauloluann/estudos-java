package Estudo03;

public class Aluno {
    public String nome;
    public int nota;

    public void verificaraprovacao() {
        if (this.nota >= 7) {
            System.out.println(this.nome + " - " + "Aprovado" + " - " + this.nota);
        } else if (this.nota <= 5 && this.nota < 6) {
            System.out.println(this.nome + " - " + "Recuperaçao" + " - " + this.nota);
        } else {
            System.out.println(this.nome + " - " + "Reprovado" + " - " + this.nota);
        }
    }
}

