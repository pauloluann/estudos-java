package Estudo09;

  public class Pessoa {

      String nome;
      int idade;
      String ano;
      double salario;
      public Modelo carro;

      public void exibir() {
          System.out.println("Nome: " + this.nome);
          System.out.println("idade: " + this.idade);
          System.out.println("Ano atual: " +  this.ano);
          System.out.println("Salario atual: " + this.salario);

          System.out.println("Carro Modelo: " + this.carro.nome);
          System.out.println("Ano: " + this.carro.ano);
          System.out.println("Preço: " +  this.carro.preço);

  }
}

