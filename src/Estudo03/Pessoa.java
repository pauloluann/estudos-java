package Estudo03;

public class Pessoa {
    public String nome;
    public int idade;


    public void verificarIdade() {
        if (this.idade >= 18) {
            System.out.println(this.nome + " - " + "Maior de idade" + " - " + this.idade);
        } else {
            System.out.println(this.nome + " - " + "Menor de idade" + " - " + this.idade);
        }
    }

    void classificaridade() {
        if (this.idade <= 12) {
            System.out.println(this.nome + " - " + "Criança" + " - " + this.idade);
        } else if (this.idade >= 13 && this.idade <= 17) {
            System.out.println(this.nome + " - " + "Adolescente" + " - " + this.idade);
        } else {
            System.out.println(this.nome + " - " + "Adulto" + " - " + this.idade);
        }
    }
}


