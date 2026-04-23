package Estudo40;

public class Atendimento {
    Cliente cliente;

    Atendimento(Cliente cliente) {
        this.cliente = cliente;

    }
    public String verificarPrioridade() {
       if(cliente.getTipo().equalsIgnoreCase("vip")) {
          return ("Atendimento prioritario");
       } else {
          return ("Atendimento normal");

       }
    }

}
