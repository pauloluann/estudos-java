package Estudo44;

public class Cliente {
     String nomeCompleto;
     String tipo;

     Cliente(String nomeCompleto, String tipo) {
         this.nomeCompleto = nomeCompleto;
         this.tipo = tipo;
     }

     public String getPrimeiroNome() {
         String[] PrimeiroNome = nomeCompleto.split(" ");
         return PrimeiroNome[0].toUpperCase();
     }
     public String getNomeCompleto() {
         return nomeCompleto;
     }
     public String getTipo() {
         return tipo;

    }
}
